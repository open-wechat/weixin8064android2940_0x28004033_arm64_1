package com.tenpay.ndk;

/* loaded from: classes7.dex */
public class MessageDigestUtil {
    public static String bytesToHex(byte[] bArr) {
        StringBuilder sb6 = new StringBuilder("");
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b16 : bArr) {
            String hexString = Integer.toHexString(b16 & 255);
            if (hexString.length() < 2) {
                sb6.append(0);
            }
            sb6.append(hexString.toUpperCase());
        }
        return sb6.toString();
    }

    private native byte[] doSHA256(byte[] bArr);

    public String getSHA256Hex(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            byte[] bArrDoSHA256 = doSHA256(bArr);
            if (bArrDoSHA256 != null) {
                return bytesToHex(bArrDoSHA256);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
