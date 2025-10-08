package com.google.android.gms.common.util;

/* loaded from: classes6.dex */
public class Hex {
    private static final char[] zzzz = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final char[] zzaaa = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String bytesToColonDelimitedStringLowercase(byte[] bArr) {
        if (bArr.length == 0) {
            return new String();
        }
        char[] cArr = new char[(bArr.length * 3) - 1];
        int i16 = 0;
        int i17 = 0;
        while (i16 < bArr.length - 1) {
            int i18 = bArr[i16] & 255;
            int i19 = i17 + 1;
            char[] cArr2 = zzaaa;
            cArr[i17] = cArr2[i18 >>> 4];
            int i26 = i19 + 1;
            cArr[i19] = cArr2[i18 & 15];
            cArr[i26] = ':';
            i16++;
            i17 = i26 + 1;
        }
        int i27 = bArr[bArr.length - 1] & 255;
        char[] cArr3 = zzaaa;
        cArr[i17] = cArr3[i27 >>> 4];
        cArr[i17 + 1] = cArr3[i27 & 15];
        return new String(cArr);
    }

    public static String bytesToColonDelimitedStringUppercase(byte[] bArr) {
        if (bArr.length == 0) {
            return new String();
        }
        char[] cArr = new char[(bArr.length * 3) - 1];
        int i16 = 0;
        int i17 = 0;
        while (i16 < bArr.length - 1) {
            int i18 = bArr[i16] & 255;
            int i19 = i17 + 1;
            char[] cArr2 = zzzz;
            cArr[i17] = cArr2[i18 >>> 4];
            int i26 = i19 + 1;
            cArr[i19] = cArr2[i18 & 15];
            cArr[i26] = ':';
            i16++;
            i17 = i26 + 1;
        }
        int i27 = bArr[bArr.length - 1] & 255;
        char[] cArr3 = zzzz;
        cArr[i17] = cArr3[i27 >>> 4];
        cArr[i17 + 1] = cArr3[i27 & 15];
        return new String(cArr);
    }

    public static String bytesToStringLowercase(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i16 = 0;
        for (byte b16 : bArr) {
            int i17 = b16 & 255;
            int i18 = i16 + 1;
            char[] cArr2 = zzaaa;
            cArr[i16] = cArr2[i17 >>> 4];
            i16 = i18 + 1;
            cArr[i18] = cArr2[i17 & 15];
        }
        return new String(cArr);
    }

    public static String bytesToStringUppercase(byte[] bArr) {
        return bytesToStringUppercase(bArr, false);
    }

    public static byte[] colonDelimitedStringToBytes(String str) {
        return stringToBytes(str.replace(":", ""));
    }

    public static byte[] stringToBytes(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("Hex string has odd number of characters");
        }
        byte[] bArr = new byte[length / 2];
        int i16 = 0;
        while (i16 < length) {
            int i17 = i16 + 2;
            bArr[i16 / 2] = (byte) Integer.parseInt(str.substring(i16, i17), 16);
            i16 = i17;
        }
        return bArr;
    }

    public static String bytesToStringUppercase(byte[] bArr, boolean z16) {
        int length = bArr.length;
        StringBuilder sb6 = new StringBuilder(length << 1);
        for (int i16 = 0; i16 < length && (!z16 || i16 != length - 1 || (bArr[i16] & 255) != 0); i16++) {
            char[] cArr = zzzz;
            sb6.append(cArr[(bArr[i16] & 240) >>> 4]);
            sb6.append(cArr[bArr[i16] & 15]);
        }
        return sb6.toString();
    }
}
