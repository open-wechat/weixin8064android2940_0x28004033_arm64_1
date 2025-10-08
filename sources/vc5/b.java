package vc5;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes8.dex */
public abstract class b {
    public static byte[] a(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException {
        if (bArr2 != null && bArr2.length > 16) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bArr2);
                bArr2 = messageDigest.digest();
            } catch (NoSuchAlgorithmException unused) {
                bArr2 = null;
            }
        }
        if (bArr == null || bArr2 == null || bArr.length == 0) {
            return bArr;
        }
        int length = bArr.length % 4 == 0 ? (bArr.length >>> 2) + 1 : (bArr.length >>> 2) + 2;
        int[] iArr = new int[length];
        b(bArr, iArr);
        int i16 = length - 1;
        iArr[i16] = bArr.length;
        int length2 = bArr2.length % 4 == 0 ? bArr2.length >>> 2 : (bArr2.length >>> 2) + 1;
        int i17 = length2 >= 4 ? length2 : 4;
        int[] iArr2 = new int[i17];
        int i18 = 0;
        for (int i19 = 0; i19 < i17; i19++) {
            iArr2[i19] = 0;
        }
        b(bArr2, iArr2);
        int i26 = iArr[i16];
        int i27 = iArr[0];
        int i28 = (52 / (i16 + 1)) + 6;
        int i29 = 0;
        while (true) {
            int i36 = i28 - 1;
            if (i28 <= 0) {
                break;
            }
            i29 -= 1640531527;
            int i37 = (i29 >>> 2) & 3;
            int i38 = 0;
            while (i38 < i16) {
                int i39 = i38 + 1;
                int i46 = iArr[i39];
                i26 = ((((i26 >>> 5) ^ (i46 << 2)) + ((i46 >>> 3) ^ (i26 << 4))) ^ ((i46 ^ i29) + (i26 ^ iArr2[(i38 & 3) ^ i37]))) + iArr[i38];
                iArr[i38] = i26;
                i38 = i39;
            }
            int i47 = iArr[0];
            i26 = ((((i26 >>> 5) ^ (i47 << 2)) + ((i47 >>> 3) ^ (i26 << 4))) ^ ((i47 ^ i29) + (i26 ^ iArr2[i37 ^ (i38 & 3)]))) + iArr[i16];
            iArr[i16] = i26;
            i28 = i36;
        }
        int i48 = length << 2;
        byte[] bArr3 = new byte[i48];
        int i49 = i48 >> 2;
        if (i49 > length) {
            i49 = length;
        }
        int i56 = 0;
        while (i18 < i49) {
            int i57 = i56 + 1;
            int i58 = iArr[i18];
            bArr3[i56] = (byte) (i58 & 255);
            int i59 = i57 + 1;
            bArr3[i57] = (byte) ((i58 >>> 8) & 255);
            int i66 = i59 + 1;
            bArr3[i59] = (byte) ((i58 >>> 16) & 255);
            i56 = i66 + 1;
            bArr3[i66] = (byte) ((i58 >>> 24) & 255);
            i18++;
        }
        if (length > i49 && i56 < i48) {
            bArr3[i56] = (byte) (iArr[i18] & 255);
            int i67 = 8;
            for (int i68 = i56 + 1; i67 <= 24 && i68 < i48; i68++) {
                bArr3[i68] = (byte) ((iArr[i18] >>> i67) & 255);
                i67 += 8;
            }
        }
        return bArr3;
    }

    public static void b(byte[] bArr, int[] iArr) {
        int length = bArr.length >> 2;
        int i16 = 0;
        int i17 = 0;
        while (i16 < length) {
            int i18 = i17 + 1;
            int i19 = bArr[i17] & 255;
            iArr[i16] = i19;
            int i26 = i18 + 1;
            int i27 = i19 | ((bArr[i18] & 255) << 8);
            iArr[i16] = i27;
            int i28 = i26 + 1;
            int i29 = i27 | ((bArr[i26] & 255) << 16);
            iArr[i16] = i29;
            iArr[i16] = i29 | ((bArr[i28] & 255) << 24);
            i16++;
            i17 = i28 + 1;
        }
        if (i17 < bArr.length) {
            int i36 = i17 + 1;
            iArr[i16] = bArr[i17] & 255;
            int i37 = 8;
            while (i36 < bArr.length) {
                iArr[i16] = iArr[i16] | ((bArr[i36] & 255) << i37);
                i36++;
                i37 += 8;
            }
        }
    }
}
