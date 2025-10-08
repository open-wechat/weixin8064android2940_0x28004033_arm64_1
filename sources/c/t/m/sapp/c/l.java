package c.t.m.sapp.c;

import android.util.Base64;
import com.tencent.mapsdk.internal.rv;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes6.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f18896a = {84, 101, 110, 99, 101, 110, 116, 76, 111, 99, 97, 116, 105, 111, 110, 49};

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f18897b = new byte[0];

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f18898c = new byte[0];

    public static String a(String str) {
        try {
            return new String(a(Base64.decode(str.getBytes(), 2)), rv.f32703b);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String b(String str, String str2) {
        return a(str, str2, 1);
    }

    public static byte[] a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    public static byte[] a(byte[] bArr, int i16, int i17) {
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, 16);
        return a(bArr, i16 + 16, i17 - 16, bArr2, bArr2, 2);
    }

    public static byte[] a(byte[] bArr, int i16, int i17, byte[] bArr2, byte[] bArr3, int i18) {
        if (i18 != 1 && i18 != 2) {
            throw new IllegalArgumentException("wrong mode.");
        }
        if (bArr != null && bArr.length != 0 && i16 >= 0 && i17 > 0) {
            try {
                Cipher cipherA = a(bArr2, bArr3, i18);
                return cipherA == null ? f18898c : cipherA.doFinal(bArr, i16, i17);
            } catch (Throwable unused) {
                return f18898c;
            }
        }
        return f18898c;
    }

    public static Cipher a(byte[] bArr, byte[] bArr2, int i16) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(i16, secretKeySpec, new IvParameterSpec(bArr2));
        return cipher;
    }

    public static Cipher a(String str, int i16) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(rv.f32703b), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(i16, secretKeySpec, new IvParameterSpec(f18896a));
        return cipher;
    }

    public static String a(String str, String str2, int i16) {
        byte[] bArrDecode;
        if (i16 != 1 && i16 != 2) {
            throw new IllegalArgumentException("wrong mode.");
        }
        if (str != null && str.length() != 0) {
            try {
                if (i16 == 1) {
                    bArrDecode = str.getBytes();
                } else {
                    bArrDecode = i16 == 2 ? Base64.decode(str.getBytes(), 2) : null;
                }
                if (bArrDecode != null && bArrDecode.length != 0) {
                    byte[] bArrA = a(bArrDecode, str2, i16);
                    if (i16 == 1) {
                        return Base64.encodeToString(bArrA, 2);
                    }
                    if (i16 == 2) {
                        return new String(bArrA);
                    }
                    return null;
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    public static byte[] a(byte[] bArr, String str, int i16) {
        if (i16 != 1 && i16 != 2) {
            throw new IllegalArgumentException("wrong mode.");
        }
        if (bArr != null && bArr.length != 0) {
            try {
                Cipher cipherA = a(str, i16);
                if (cipherA == null) {
                    return f18897b;
                }
                return cipherA.doFinal(bArr);
            } catch (Throwable unused) {
                return f18897b;
            }
        }
        return f18897b;
    }

    public static String a(String str, String str2) {
        return a(str, str2, 2);
    }

    public static byte[] a(byte[] bArr, String str) {
        return a(bArr, str, 2);
    }
}
