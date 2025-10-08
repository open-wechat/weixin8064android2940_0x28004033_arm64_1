package oy0;

import java.io.UnsupportedEncodingException;

/* loaded from: classes14.dex */
public abstract class d {
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e4, code lost:
    
        if (r6 == 1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e6, code lost:
    
        if (r6 == 2) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e8, code lost:
    
        if (r6 == 3) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ea, code lost:
    
        if (r6 == 4) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ed, code lost:
    
        r14 = r8 + 1;
        r3[r8] = (byte) (r7 >> 10);
        r8 = r14 + 1;
        r3[r14] = (byte) (r7 >> 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00fc, code lost:
    
        r3[r8] = (byte) (r7 >> 4);
        r8 = r8 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] a(java.lang.String r14, int r15) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oy0.d.a(java.lang.String, int):byte[]");
    }

    public static byte[] b(byte[] bArr, int i16) {
        int length = bArr.length;
        int i17 = 0;
        boolean z16 = (i16 & 1) == 0;
        boolean z17 = (i16 & 2) == 0;
        boolean z18 = (i16 & 4) != 0;
        byte[] bArr2 = (i16 & 8) == 0 ? c.f323079a : c.f323080b;
        int i18 = z17 ? 19 : -1;
        int i19 = (length / 3) * 4;
        if (!z16) {
            int i26 = length % 3;
            if (i26 == 1) {
                i19 += 2;
            } else if (i26 == 2) {
                i19 += 3;
            }
        } else if (length % 3 > 0) {
            i19 += 4;
        }
        if (z17 && length > 0) {
            i19 += (((length - 1) / 57) + 1) * (z18 ? 2 : 1);
        }
        byte[] bArr3 = new byte[i19];
        int i27 = length + 0;
        int i28 = i18;
        int i29 = 0;
        while (true) {
            int i36 = i17 + 3;
            if (i36 > i27) {
                break;
            }
            int i37 = (bArr[i17 + 2] & 255) | ((bArr[i17 + 1] & 255) << 8) | ((bArr[i17] & 255) << 16);
            bArr3[i29] = bArr2[(i37 >> 18) & 63];
            bArr3[i29 + 1] = bArr2[(i37 >> 12) & 63];
            bArr3[i29 + 2] = bArr2[(i37 >> 6) & 63];
            bArr3[i29 + 3] = bArr2[i37 & 63];
            i29 += 4;
            i28--;
            if (i28 == 0) {
                if (z18) {
                    bArr3[i29] = 13;
                    i29++;
                }
                bArr3[i29] = 10;
                i29++;
                i28 = 19;
            }
            i17 = i36;
        }
        int i38 = i17 + 0;
        if (i38 == i27 - 1) {
            int i39 = (bArr[i17] & 255) << 4;
            int i46 = i29 + 1;
            bArr3[i29] = bArr2[(i39 >> 6) & 63];
            int i47 = i46 + 1;
            bArr3[i46] = bArr2[i39 & 63];
            if (z16) {
                int i48 = i47 + 1;
                bArr3[i47] = 61;
                i47 = i48 + 1;
                bArr3[i48] = 61;
            }
            if (z17) {
                if (z18) {
                    bArr3[i47] = 13;
                    i47++;
                }
                bArr3[i47] = 10;
            }
        } else if (i38 == i27 - 2) {
            int i49 = ((bArr[i17 + 1] & 255) << 2) | ((bArr[i17] & 255) << 10);
            int i56 = i29 + 1;
            bArr3[i29] = bArr2[(i49 >> 12) & 63];
            int i57 = i56 + 1;
            bArr3[i56] = bArr2[(i49 >> 6) & 63];
            int i58 = i57 + 1;
            bArr3[i57] = bArr2[i49 & 63];
            if (z16) {
                bArr3[i58] = 61;
                i58++;
            }
            if (z17) {
                if (z18) {
                    bArr3[i58] = 13;
                    i58++;
                }
                bArr3[i58] = 10;
            }
        } else if (z17 && i29 > 0 && i28 != 19) {
            if (z18) {
                bArr3[i29] = 13;
                i29++;
            }
            bArr3[i29] = 10;
        }
        return bArr3;
    }

    public static String c(byte[] bArr, int i16) {
        try {
            return new String(b(bArr, i16), "US-ASCII");
        } catch (UnsupportedEncodingException e16) {
            throw new AssertionError(e16);
        }
    }
}
