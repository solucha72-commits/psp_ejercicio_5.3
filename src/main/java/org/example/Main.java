package org.example;

import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.*;
import java.util.Base64;

public class Main {
    public static void main(String[] args) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {

        String mensaje="mensaje ejercicio 5.3";
        System.out.println(mensaje);
        //1 generar AES
        KeyGenerator generador= KeyGenerator.getInstance("AES");
        generador.init(128);
        SecretKey claveAES = generador.generateKey();

        //2 cifrar mensaje AES
        Cipher cifradoAES=Cipher.getInstance("AES");
        cifradoAES.init(Cipher.ENCRYPT_MODE,claveAES);
        byte[] mensajecifrado=cifradoAES.doFinal(mensaje.getBytes());

        //3 generar PAR claves RSA
        KeyPairGenerator generadorRSA= KeyPairGenerator.getInstance("RSA");
        generadorRSA.initialize(2048);
        KeyPair par_de_claves = generadorRSA.generateKeyPair();

        PublicKey clave_publica=par_de_claves.getPublic();
        PrivateKey clave_privada=par_de_claves.getPrivate();

        System.out.println("Clave Pública: "+clave_publica+"\n");
        System.out.println("Clave Privada: "+clave_privada);

        //4 Cifre la clave AES con la clave pública RSA
        Cipher cifradoRSA = Cipher.getInstance("RSA");
        cifradoRSA.init(Cipher.ENCRYPT_MODE,par_de_claves.getPublic());
        byte[] claveAESCifrada = cifradoRSA.doFinal(claveAES.getEncoded());


        //5 Muestre por pantalla el mensaje cifrado y la clave AES cifrada
        System.out.println("Mensaje cifrado (AES): "
                + Base64.getEncoder().encodeToString(mensajecifrado));

        System.out.println("Clave AES cifrada (RSA): "
                + Base64.getEncoder().encodeToString(claveAESCifrada));

        //6descrigrar la clve aes con la clave privada
        cifradoRSA.init(Cipher.DECRYPT_MODE,par_de_claves.getPrivate());
        byte[] claveAES_Descifrada=cifradoRSA.doFinal(claveAESCifrada);
        SecretKeySpec clavedescifrada = new SecretKeySpec(claveAES_Descifrada, "AES");

        System.out.println("Clave AES descifrada (Base64): "
                + Base64.getEncoder().encodeToString(clavedescifrada.getEncoded()));

        //descifrar mensaje conla clave aes simetrica descifrada
        cifradoAES.init(Cipher.DECRYPT_MODE,clavedescifrada);
        byte[] mensaje_descifrado_bytes= cifradoAES.doFinal(mensajecifrado);
        String mensaje_descifrado=new  String(mensaje_descifrado_bytes);

        System.out.println("mensaje descifrado simetrico es:  "+mensaje_descifrado);


    }
}
