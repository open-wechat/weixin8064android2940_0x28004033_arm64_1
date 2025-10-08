package um1;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes8.dex */
public abstract class s {
    public static String a(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(str2.getBytes(), "HmacSHA256"));
            String strEncodeToString = Base64.encodeToString(mac.doFinal(str.getBytes()), 2);
            m2.j("MicroMsg.CardDymanicQrcodeOfflineHelper", "hash is: " + strEncodeToString, null);
            return strEncodeToString;
        } catch (Exception e16) {
            m2.n("MicroMsg.CardDymanicQrcodeOfflineHelper", e16, "", new Object[0]);
            return "";
        }
    }

    public static String b(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException {
        byte[] bArrD = d(str.getBytes());
        int length = str2.length() / 2;
        byte[] bArr = new byte[length];
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = i16 * 2;
            bArr[i16] = Integer.valueOf(str2.substring(i17, i17 + 2), 16).byteValue();
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrD, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(2, secretKeySpec);
        return new String(cipher.doFinal(bArr));
    }

    public static String c(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException {
        byte[] bArrD = d(str.getBytes());
        byte[] bytes = str2.getBytes();
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrD, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(1, secretKeySpec);
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        if (bArrDoFinal == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder(bArrDoFinal.length * 2);
        for (int i16 = 0; i16 < bArrDoFinal.length; i16++) {
            sb6.append("0123456789ABCDEF".charAt((bArrDoFinal[i16] >> 4) & 15));
            sb6.append("0123456789ABCDEF".charAt(bArrDoFinal[i16] & 15));
        }
        return sb6.toString();
    }

    public static byte[] d(byte[] bArr) throws NoSuchAlgorithmException, NoSuchProviderException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        SecureRandom secureRandom = SecureRandom.getInstance("SHA1PRNG", "Crypto");
        secureRandom.setSeed(bArr);
        keyGenerator.init(128, secureRandom);
        return keyGenerator.generateKey().getEncoded();
    }
}
