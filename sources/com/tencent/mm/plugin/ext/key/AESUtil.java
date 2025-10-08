package com.tencent.mm.plugin.ext.key;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

/* loaded from: classes8.dex */
public class AESUtil {

    /* renamed from: a, reason: collision with root package name */
    public static SecretKey f94319a;

    /* renamed from: b, reason: collision with root package name */
    public static final char[] f94320b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static long a(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException {
        String str2;
        if (str == null || str.length() <= 0) {
            str2 = null;
        } else {
            c();
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(2, f94319a);
            str2 = new String(cipher.doFinal(d(str)), "UTF8");
        }
        return Long.valueOf(str2.trim()).longValue();
    }

    public static String b(long j16) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException {
        byte[] bArrDoFinal;
        String strValueOf = String.valueOf(j16);
        if (strValueOf == null || strValueOf.length() <= 0) {
            bArrDoFinal = null;
        } else {
            c();
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(1, f94319a);
            bArrDoFinal = cipher.doFinal(strValueOf.getBytes("UTF8"));
        }
        if (bArrDoFinal == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder(bArrDoFinal.length * 2);
        for (int i16 = 0; i16 < bArrDoFinal.length; i16++) {
            char[] cArr = f94320b;
            sb6.append(cArr[(bArrDoFinal[i16] & 240) >>> 4]);
            sb6.append(cArr[bArrDoFinal[i16] & 15]);
        }
        return sb6.toString();
    }

    public static void c() throws IOException {
        try {
            if (f94319a == null) {
                ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(d("aced00057372001f6a617661782e63727970746f2e737065632e5365637265744b6579537065635b470b66e230614d0200024c0009616c676f726974686d7400124c6a6176612f6c616e672f537472696e673b5b00036b65797400025b427870740003414553757200025b42acf317f8060854e0020000787000000010402a2173bd6f2542e5e71ee414b2e1e8")));
                f94319a = (SecretKey) objectInputStream.readObject();
                objectInputStream.close();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.AESUtil", e16, "", new Object[0]);
        }
    }

    public static final byte[] d(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = i16 * 2;
            bArr[i16] = (byte) Integer.parseInt(str.substring(i17, i17 + 2), 16);
        }
        return bArr;
    }
}
