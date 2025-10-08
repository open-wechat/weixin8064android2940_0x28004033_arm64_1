package dg4;

import com.tencent.wxmm.v2encoder;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f211207a = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, v2encoder.enumCODEC_vcodec2, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};

    public static byte[] a(String str) throws b {
        char c16;
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        byte[] bArr = f211207a;
        byte[] bArr2 = new byte[((length * 3) / 4) + 2];
        byte[] bArr3 = new byte[4];
        int i16 = 0;
        int i17 = 0;
        int iB = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            int i18 = i16 + 0;
            byte b16 = (byte) (bytes[i18] & 127);
            byte b17 = bArr[b16];
            if (b17 < -5) {
                throw new b("Bad Base64 input character at " + i16 + ": " + ((int) bytes[i18]) + "(decimal)");
            }
            if (b17 < -1) {
                c16 = 4;
            } else if (b16 == 61) {
                int i19 = length - i16;
                byte b18 = (byte) (bytes[(length - 1) + 0] & 127);
                if (i17 == 0 || i17 == 1) {
                    throw new b("invalid padding byte '=' at byte offset " + i16);
                }
                if ((i17 == 3 && i19 > 2) || (i17 == 4 && i19 > 1)) {
                    throw new b("padding byte '=' falsely signals end of encoded value at offset " + i16);
                }
                if (b18 != 61 && b18 != 10) {
                    throw new b("encoded value has invalid trailing byte");
                }
            } else {
                int i26 = i17 + 1;
                bArr3[i17] = b16;
                c16 = 4;
                if (i26 == 4) {
                    iB += b(bArr3, 0, bArr2, iB, bArr);
                    i17 = 0;
                } else {
                    i17 = i26;
                }
            }
            i16++;
        }
        if (i17 != 0) {
            if (i17 == 1) {
                throw new b("single trailing character at offset " + (length - 1));
            }
            bArr3[i17] = 61;
            iB += b(bArr3, 0, bArr2, iB, bArr);
        }
        byte[] bArr4 = new byte[iB];
        System.arraycopy(bArr2, 0, bArr4, 0, iB);
        return bArr4;
    }

    public static int b(byte[] bArr, int i16, byte[] bArr2, int i17, byte[] bArr3) {
        byte b16 = bArr[i16 + 2];
        if (b16 == 61) {
            bArr2[i17] = (byte) ((((bArr3[bArr[i16 + 1]] << 24) >>> 12) | ((bArr3[bArr[i16]] << 24) >>> 6)) >>> 16);
            return 1;
        }
        byte b17 = bArr[i16 + 3];
        if (b17 == 61) {
            int i18 = ((bArr3[bArr[i16 + 1]] << 24) >>> 12) | ((bArr3[bArr[i16]] << 24) >>> 6) | ((bArr3[b16] << 24) >>> 18);
            bArr2[i17] = (byte) (i18 >>> 16);
            bArr2[i17 + 1] = (byte) (i18 >>> 8);
            return 2;
        }
        int i19 = ((bArr3[bArr[i16 + 1]] << 24) >>> 12) | ((bArr3[bArr[i16]] << 24) >>> 6) | ((bArr3[b16] << 24) >>> 18) | ((bArr3[b17] << 24) >>> 24);
        bArr2[i17] = (byte) (i19 >> 16);
        bArr2[i17 + 1] = (byte) (i19 >> 8);
        bArr2[i17 + 2] = (byte) i19;
        return 3;
    }
}
