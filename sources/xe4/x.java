package xe4;

import com.tencent.mapsdk.internal.rv;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes8.dex */
public abstract class x {
    public static byte[] a(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        if (bArr2 == null) {
            try {
                bArr2 = "DFG#$%^#%$RGHR(&*M<><".getBytes(rv.f32703b);
            } catch (UnsupportedEncodingException unused) {
                bArr2 = null;
            }
        }
        if (bArr2 != null && bArr2.length > 16) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bArr2);
                bArr2 = messageDigest.digest();
            } catch (NoSuchAlgorithmException unused2) {
                bArr2 = null;
            }
        }
        if (bArr == null || bArr2 == null || bArr.length == 0) {
            return bArr;
        }
        if (bArr.length % 4 == 0) {
            int i16 = 8;
            if (bArr.length >= 8) {
                int length = bArr.length >>> 2;
                int[] iArr = new int[length];
                b(bArr, iArr);
                int length2 = bArr2.length % 4 == 0 ? bArr2.length >>> 2 : (bArr2.length >>> 2) + 1;
                int i17 = length2 >= 4 ? length2 : 4;
                int[] iArr2 = new int[i17];
                int i18 = 0;
                for (int i19 = 0; i19 < i17; i19++) {
                    iArr2[i19] = 0;
                }
                b(bArr2, iArr2);
                int i26 = length - 1;
                int i27 = iArr[i26];
                int i28 = iArr[0];
                for (int i29 = ((52 / (i26 + 1)) + 6) * (-1640531527); i29 != 0; i29 -= -1640531527) {
                    int i36 = (i29 >>> 2) & 3;
                    int i37 = i26;
                    while (i37 > 0) {
                        int i38 = iArr[i37 - 1];
                        i28 = iArr[i37] - (((i28 ^ i29) + (i38 ^ iArr2[(i37 & 3) ^ i36])) ^ (((i38 >>> 5) ^ (i28 << 2)) + ((i28 >>> 3) ^ (i38 << 4))));
                        iArr[i37] = i28;
                        i37--;
                    }
                    int i39 = iArr[i26];
                    i28 = iArr[0] - (((i28 ^ i29) + (iArr2[i36 ^ (i37 & 3)] ^ i39)) ^ (((i39 >>> 5) ^ (i28 << 2)) + ((i28 >>> 3) ^ (i39 << 4))));
                    iArr[0] = i28;
                }
                int i46 = iArr[i26];
                if (i46 >= 0 && i46 <= (i26 << 2)) {
                    byte[] bArr3 = new byte[i46];
                    int i47 = i46 >> 2;
                    if (i47 > i26) {
                        i47 = i26;
                    }
                    int i48 = 0;
                    while (i18 < i47) {
                        int i49 = i48 + 1;
                        int i56 = iArr[i18];
                        bArr3[i48] = (byte) (i56 & 255);
                        int i57 = i49 + 1;
                        bArr3[i49] = (byte) ((i56 >>> 8) & 255);
                        int i58 = i57 + 1;
                        bArr3[i57] = (byte) ((i56 >>> 16) & 255);
                        i48 = i58 + 1;
                        bArr3[i58] = (byte) ((i56 >>> 24) & 255);
                        i18++;
                    }
                    if (i26 > i47 && i48 < i46) {
                        bArr3[i48] = (byte) (iArr[i18] & 255);
                        for (int i59 = i48 + 1; i16 <= 24 && i59 < i46; i59++) {
                            bArr3[i59] = (byte) ((iArr[i18] >>> i16) & 255);
                            i16 += 8;
                        }
                    }
                    return bArr3;
                }
            }
        }
        return null;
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
