package uc5;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* loaded from: classes8.dex */
public abstract class a {
    public static String a(byte[] bArr) throws NoSuchAlgorithmException {
        byte[] bArrDigest;
        try {
            byte[] bArr2 = new byte[3];
            for (int i16 = 0; i16 < 3; i16++) {
                int i17 = i16 * 2;
                bArr2[i16] = Integer.valueOf("4D4435".substring(i17, i17 + 2), 16).byteValue();
            }
            MessageDigest messageDigest = MessageDigest.getInstance(new String(bArr2));
            messageDigest.update(bArr);
            bArrDigest = messageDigest.digest();
        } catch (NoSuchAlgorithmException unused) {
            bArrDigest = null;
        }
        StringBuffer stringBuffer = new StringBuffer(bArrDigest.length);
        for (byte b16 : bArrDigest) {
            String hexString = Integer.toHexString(b16 & 255);
            if (hexString.length() < 2) {
                stringBuffer.append(0);
            }
            stringBuffer.append(hexString.toUpperCase(Locale.getDefault()));
        }
        return stringBuffer.toString();
    }
}
