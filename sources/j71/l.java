package j71;

import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: classes8.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f278084a = {18, 52, 86, 120, -112, -85, -51, -17};

    /* renamed from: b, reason: collision with root package name */
    public static String f278085b = null;

    public static String a(String str, String str2, String str3) throws Exception {
        if (str == null || str.isEmpty() || !str.equals("des")) {
            return null;
        }
        if (str2 == null || str2.length() < 8) {
            throw new Exception("secret key is not available");
        }
        byte[] bArrA = b.a(str3);
        if (bArrA.length == 0) {
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            g.p(3, "SecretUtils", "start decode milles time = " + jCurrentTimeMillis, null);
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(str2.getBytes()));
            Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
            cipher.init(2, secretKeyGenerateSecret, new IvParameterSpec(f278084a));
            String str4 = new String(cipher.doFinal(bArrA));
            g.p(3, "SecretUtils", "end decode milles time = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            return str4;
        } catch (Exception e16) {
            g.p(6, "SecretUtils", "decode des error" + g.h(e16, false), null);
            throw e16;
        }
    }

    public static String b(String str, String str2, String str3) throws Exception {
        if (str == null || str.isEmpty() || !str.equals("des")) {
            return null;
        }
        if (str2 == null || str2.length() < 8) {
            throw new Exception("secret key is not available");
        }
        if (str3 == null || str3.isEmpty()) {
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            g.p(3, "SecretUtils", "start encode milles time = " + jCurrentTimeMillis, null);
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(str2.getBytes()));
            Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
            cipher.init(1, secretKeyGenerateSecret, new IvParameterSpec(f278084a));
            String strB = b.b(cipher.doFinal(str3.getBytes()));
            g.p(3, "SecretUtils", "end encode milles time = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
            return strB;
        } catch (Exception e16) {
            g.p(6, "SecretUtils", "encode des error" + g.h(e16, false), null);
            throw e16;
        }
    }

    public static synchronized String c() {
        String string;
        if (f278085b == null) {
            try {
                byte[] bArr = new byte[20];
                SecureRandom.getInstance("SHA1PRNG").nextBytes(bArr);
                StringBuffer stringBuffer = new StringBuffer(40);
                for (int i16 = 0; i16 < 20; i16++) {
                    byte b16 = bArr[i16];
                    stringBuffer.append("0123456789ABCDEF".charAt((b16 >> 4) & 15));
                    stringBuffer.append("0123456789ABCDEF".charAt(b16 & 15));
                }
                string = stringBuffer.toString();
            } catch (Exception unused) {
                string = null;
            }
            f278085b = string;
        }
        return f278085b;
    }
}
