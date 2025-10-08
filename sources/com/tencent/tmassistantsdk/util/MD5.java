package com.tencent.tmassistantsdk.util;

import com.tencent.mm.vfs.w6;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;

/* loaded from: classes6.dex */
public class MD5 {
    static final byte[] PADDING = {-128, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    static final int S11 = 7;
    static final int S12 = 12;
    static final int S13 = 17;
    static final int S14 = 22;
    static final int S21 = 5;
    static final int S22 = 9;
    static final int S23 = 14;
    static final int S24 = 20;
    static final int S31 = 4;
    static final int S32 = 11;
    static final int S33 = 16;
    static final int S34 = 23;
    static final int S41 = 6;
    static final int S42 = 10;
    static final int S43 = 15;
    static final int S44 = 21;
    protected final long[] state = new long[4];
    protected final long[] count = new long[2];
    protected final byte[] buffer = new byte[64];
    protected final byte[] digest = new byte[16];

    public MD5() {
        md5Init();
    }

    private void Decode(long[] jArr, byte[] bArr, int i16) {
        int i17 = 0;
        for (int i18 = 0; i18 < i16; i18 += 4) {
            jArr[i17] = b2iu(bArr[i18]) | (b2iu(bArr[i18 + 1]) << 8) | (b2iu(bArr[i18 + 2]) << 16) | (b2iu(bArr[i18 + 3]) << 24);
            i17++;
        }
    }

    private void Encode(byte[] bArr, long[] jArr, int i16) {
        int i17 = 0;
        for (int i18 = 0; i18 < i16; i18 += 4) {
            long j16 = jArr[i17];
            bArr[i18] = (byte) (j16 & 255);
            bArr[i18 + 1] = (byte) ((j16 >>> 8) & 255);
            bArr[i18 + 2] = (byte) ((j16 >>> 16) & 255);
            bArr[i18 + 3] = (byte) ((j16 >>> 24) & 255);
            i17++;
        }
    }

    private long F(long j16, long j17, long j18) {
        return ((~j16) & j18) | (j17 & j16);
    }

    private long FF(long j16, long j17, long j18, long j19, long j26, long j27, long j28) {
        int iF = (int) (F(j17, j18, j19) + j26 + j28 + j16);
        return ((iF >>> ((int) (32 - j27))) | (iF << ((int) j27))) + j17;
    }

    private long G(long j16, long j17, long j18) {
        return (j16 & j18) | (j17 & (~j18));
    }

    private long GG(long j16, long j17, long j18, long j19, long j26, long j27, long j28) {
        int iG = (int) (G(j17, j18, j19) + j26 + j28 + j16);
        return ((iG >>> ((int) (32 - j27))) | (iG << ((int) j27))) + j17;
    }

    private long H(long j16, long j17, long j18) {
        return (j16 ^ j17) ^ j18;
    }

    private long HH(long j16, long j17, long j18, long j19, long j26, long j27, long j28) {
        int iH = (int) (H(j17, j18, j19) + j26 + j28 + j16);
        return ((iH >>> ((int) (32 - j27))) | (iH << ((int) j27))) + j17;
    }

    private long I(long j16, long j17, long j18) {
        return (j16 | (~j18)) ^ j17;
    }

    private long II(long j16, long j17, long j18, long j19, long j26, long j27, long j28) {
        int I = (int) (I(j17, j18, j19) + j26 + j28 + j16);
        return ((I >>> ((int) (32 - j27))) | (I << ((int) j27))) + j17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    public static long b2iu(byte b16) {
        byte b17 = b16;
        if (b16 < 0) {
            b17 = b16 & 255;
        }
        return b17;
    }

    public static String byteHEX(byte b16) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        return new String(new char[]{cArr[(b16 >>> 4) & 15], cArr[b16 & 15]});
    }

    public static String convertHashToString(byte[] bArr) {
        String str = "";
        if (bArr == null) {
            return "";
        }
        for (byte b16 : bArr) {
            str = str + Integer.toString((b16 & 255) + 256, 16).substring(1);
        }
        return str.toUpperCase();
    }

    public static String fileToMD5(String str) throws Throwable {
        Throwable th6;
        InputStream inputStreamF;
        try {
            inputStreamF = w6.F(str);
        } catch (Exception unused) {
            inputStreamF = null;
        } catch (Throwable th7) {
            th6 = th7;
            inputStreamF = null;
        }
        try {
            byte[] bArr = new byte[1024];
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            int i16 = 0;
            while (i16 != -1) {
                i16 = inputStreamF.read(bArr);
                if (i16 > 0) {
                    messageDigest.update(bArr, 0, i16);
                }
            }
            String strConvertHashToString = convertHashToString(messageDigest.digest());
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (Exception unused2) {
                }
            }
            return strConvertHashToString;
        } catch (Exception unused3) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (Exception unused4) {
                }
            }
            return null;
        } catch (Throwable th8) {
            th6 = th8;
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (Exception unused5) {
                }
            }
            throw th6;
        }
    }

    private void md5Final() {
        byte[] bArr = new byte[8];
        Encode(bArr, this.count, 8);
        int i16 = ((int) (this.count[0] >>> 3)) & 63;
        md5Update(PADDING, i16 < 56 ? 56 - i16 : 120 - i16);
        md5Update(bArr, 8);
        Encode(this.digest, this.state, 16);
    }

    private void md5Init() {
        long[] jArr = this.count;
        jArr[0] = 0;
        jArr[1] = 0;
        long[] jArr2 = this.state;
        jArr2[0] = 1732584193;
        jArr2[1] = 4023233417L;
        jArr2[2] = 2562383102L;
        jArr2[3] = 271733878;
    }

    private void md5Memcpy(byte[] bArr, byte[] bArr2, int i16, int i17, int i18) {
        for (int i19 = 0; i19 < i18; i19++) {
            bArr[i16 + i19] = bArr2[i17 + i19];
        }
    }

    private void md5Transform(byte[] bArr) {
        long[] jArr = this.state;
        long j16 = jArr[0];
        long j17 = jArr[1];
        long j18 = jArr[2];
        long j19 = jArr[3];
        long[] jArr2 = new long[16];
        Decode(jArr2, bArr, 64);
        long jFF = FF(j16, j17, j18, j19, jArr2[0], 7L, 3614090360L);
        long jFF2 = FF(j19, jFF, j17, j18, jArr2[1], 12L, 3905402710L);
        long jFF3 = FF(j18, jFF2, jFF, j17, jArr2[2], 17L, 606105819L);
        long jFF4 = FF(j17, jFF3, jFF2, jFF, jArr2[3], 22L, 3250441966L);
        long jFF5 = FF(jFF, jFF4, jFF3, jFF2, jArr2[4], 7L, 4118548399L);
        long jFF6 = FF(jFF2, jFF5, jFF4, jFF3, jArr2[5], 12L, 1200080426L);
        long jFF7 = FF(jFF3, jFF6, jFF5, jFF4, jArr2[6], 17L, 2821735955L);
        long jFF8 = FF(jFF4, jFF7, jFF6, jFF5, jArr2[7], 22L, 4249261313L);
        long jFF9 = FF(jFF5, jFF8, jFF7, jFF6, jArr2[8], 7L, 1770035416L);
        long jFF10 = FF(jFF6, jFF9, jFF8, jFF7, jArr2[9], 12L, 2336552879L);
        long jFF11 = FF(jFF7, jFF10, jFF9, jFF8, jArr2[10], 17L, 4294925233L);
        long jFF12 = FF(jFF8, jFF11, jFF10, jFF9, jArr2[11], 22L, 2304563134L);
        long jFF13 = FF(jFF9, jFF12, jFF11, jFF10, jArr2[12], 7L, 1804603682L);
        long jFF14 = FF(jFF10, jFF13, jFF12, jFF11, jArr2[13], 12L, 4254626195L);
        long jFF15 = FF(jFF11, jFF14, jFF13, jFF12, jArr2[14], 17L, 2792965006L);
        long jFF16 = FF(jFF12, jFF15, jFF14, jFF13, jArr2[15], 22L, 1236535329L);
        long jGG = GG(jFF13, jFF16, jFF15, jFF14, jArr2[1], 5L, 4129170786L);
        long jGG2 = GG(jFF14, jGG, jFF16, jFF15, jArr2[6], 9L, 3225465664L);
        long jGG3 = GG(jFF15, jGG2, jGG, jFF16, jArr2[11], 14L, 643717713L);
        long jGG4 = GG(jFF16, jGG3, jGG2, jGG, jArr2[0], 20L, 3921069994L);
        long jGG5 = GG(jGG, jGG4, jGG3, jGG2, jArr2[5], 5L, 3593408605L);
        long jGG6 = GG(jGG2, jGG5, jGG4, jGG3, jArr2[10], 9L, 38016083L);
        long jGG7 = GG(jGG3, jGG6, jGG5, jGG4, jArr2[15], 14L, 3634488961L);
        long jGG8 = GG(jGG4, jGG7, jGG6, jGG5, jArr2[4], 20L, 3889429448L);
        long jGG9 = GG(jGG5, jGG8, jGG7, jGG6, jArr2[9], 5L, 568446438L);
        long jGG10 = GG(jGG6, jGG9, jGG8, jGG7, jArr2[14], 9L, 3275163606L);
        long jGG11 = GG(jGG7, jGG10, jGG9, jGG8, jArr2[3], 14L, 4107603335L);
        long jGG12 = GG(jGG8, jGG11, jGG10, jGG9, jArr2[8], 20L, 1163531501L);
        long jGG13 = GG(jGG9, jGG12, jGG11, jGG10, jArr2[13], 5L, 2850285829L);
        long jGG14 = GG(jGG10, jGG13, jGG12, jGG11, jArr2[2], 9L, 4243563512L);
        long jGG15 = GG(jGG11, jGG14, jGG13, jGG12, jArr2[7], 14L, 1735328473L);
        long jGG16 = GG(jGG12, jGG15, jGG14, jGG13, jArr2[12], 20L, 2368359562L);
        long jHH = HH(jGG13, jGG16, jGG15, jGG14, jArr2[5], 4L, 4294588738L);
        long jHH2 = HH(jGG14, jHH, jGG16, jGG15, jArr2[8], 11L, 2272392833L);
        long jHH3 = HH(jGG15, jHH2, jHH, jGG16, jArr2[11], 16L, 1839030562L);
        long jHH4 = HH(jGG16, jHH3, jHH2, jHH, jArr2[14], 23L, 4259657740L);
        long jHH5 = HH(jHH, jHH4, jHH3, jHH2, jArr2[1], 4L, 2763975236L);
        long jHH6 = HH(jHH2, jHH5, jHH4, jHH3, jArr2[4], 11L, 1272893353L);
        long jHH7 = HH(jHH3, jHH6, jHH5, jHH4, jArr2[7], 16L, 4139469664L);
        long jHH8 = HH(jHH4, jHH7, jHH6, jHH5, jArr2[10], 23L, 3200236656L);
        long jHH9 = HH(jHH5, jHH8, jHH7, jHH6, jArr2[13], 4L, 681279174L);
        long jHH10 = HH(jHH6, jHH9, jHH8, jHH7, jArr2[0], 11L, 3936430074L);
        long jHH11 = HH(jHH7, jHH10, jHH9, jHH8, jArr2[3], 16L, 3572445317L);
        long jHH12 = HH(jHH8, jHH11, jHH10, jHH9, jArr2[6], 23L, 76029189L);
        long jHH13 = HH(jHH9, jHH12, jHH11, jHH10, jArr2[9], 4L, 3654602809L);
        long jHH14 = HH(jHH10, jHH13, jHH12, jHH11, jArr2[12], 11L, 3873151461L);
        long jHH15 = HH(jHH11, jHH14, jHH13, jHH12, jArr2[15], 16L, 530742520L);
        long jHH16 = HH(jHH12, jHH15, jHH14, jHH13, jArr2[2], 23L, 3299628645L);
        long jII = II(jHH13, jHH16, jHH15, jHH14, jArr2[0], 6L, 4096336452L);
        long jII2 = II(jHH14, jII, jHH16, jHH15, jArr2[7], 10L, 1126891415L);
        long jII3 = II(jHH15, jII2, jII, jHH16, jArr2[14], 15L, 2878612391L);
        long jII4 = II(jHH16, jII3, jII2, jII, jArr2[5], 21L, 4237533241L);
        long jII5 = II(jII, jII4, jII3, jII2, jArr2[12], 6L, 1700485571L);
        long jII6 = II(jII2, jII5, jII4, jII3, jArr2[3], 10L, 2399980690L);
        long jII7 = II(jII3, jII6, jII5, jII4, jArr2[10], 15L, 4293915773L);
        long jII8 = II(jII4, jII7, jII6, jII5, jArr2[1], 21L, 2240044497L);
        long jII9 = II(jII5, jII8, jII7, jII6, jArr2[8], 6L, 1873313359L);
        long jII10 = II(jII6, jII9, jII8, jII7, jArr2[15], 10L, 4264355552L);
        long jII11 = II(jII7, jII10, jII9, jII8, jArr2[6], 15L, 2734768916L);
        long jII12 = II(jII8, jII11, jII10, jII9, jArr2[13], 21L, 1309151649L);
        long jII13 = II(jII9, jII12, jII11, jII10, jArr2[4], 6L, 4149444226L);
        long jII14 = II(jII10, jII13, jII12, jII11, jArr2[11], 10L, 3174756917L);
        long jII15 = II(jII11, jII14, jII13, jII12, jArr2[2], 15L, 718787259L);
        long jII16 = II(jII12, jII15, jII14, jII13, jArr2[9], 21L, 3951481745L);
        long[] jArr3 = this.state;
        jArr3[0] = jArr3[0] + jII13;
        jArr3[1] = jArr3[1] + jII16;
        jArr3[2] = jArr3[2] + jII15;
        jArr3[3] = jArr3[3] + jII14;
    }

    private boolean md5Update(InputStream inputStream, long j16) throws IOException {
        int i16;
        byte[] bArr = new byte[64];
        long[] jArr = this.count;
        long j17 = jArr[0];
        int i17 = ((int) (j17 >>> 3)) & 63;
        long j18 = j16 << 3;
        long j19 = j17 + j18;
        jArr[0] = j19;
        if (j19 < j18) {
            jArr[1] = jArr[1] + 1;
        }
        jArr[1] = jArr[1] + (j16 >>> 29);
        int i18 = 64 - i17;
        if (j16 >= i18) {
            byte[] bArr2 = new byte[i18];
            try {
                inputStream.read(bArr2, 0, i18);
                md5Memcpy(this.buffer, bArr2, i17, 0, i18);
                md5Transform(this.buffer);
                while (i18 + 63 < j16) {
                    try {
                        inputStream.read(bArr);
                        md5Transform(bArr);
                        i18 += 64;
                    } catch (Exception unused) {
                        return false;
                    }
                }
                i16 = 0;
            } catch (Exception unused2) {
                return false;
            }
        } else {
            i16 = i17;
            i18 = 0;
        }
        int i19 = (int) (j16 - i18);
        byte[] bArr3 = new byte[i19];
        try {
            inputStream.read(bArr3);
            md5Memcpy(this.buffer, bArr3, i16, 0, i19);
            return true;
        } catch (Exception unused3) {
            return false;
        }
    }

    public static String toMD5(String str) throws IOException {
        byte[] bytes;
        try {
            bytes = str.getBytes("ISO8859_1");
        } catch (UnsupportedEncodingException unused) {
            bytes = str.getBytes();
        }
        byte[] md52 = new MD5().getMD5(bytes);
        String str2 = "";
        for (int i16 = 0; i16 < 16; i16++) {
            str2 = str2 + byteHEX(md52[i16]);
        }
        return str2;
    }

    public byte[] getMD5(byte[] bArr) throws IOException {
        md5Init();
        md5Update(new ByteArrayInputStream(bArr), bArr.length);
        md5Final();
        return this.digest;
    }

    private void md5Update(byte[] bArr, int i16) {
        int i17;
        byte[] bArr2 = new byte[64];
        long[] jArr = this.count;
        long j16 = jArr[0];
        int i18 = ((int) (j16 >>> 3)) & 63;
        long j17 = i16 << 3;
        long j18 = j16 + j17;
        jArr[0] = j18;
        if (j18 < j17) {
            jArr[1] = jArr[1] + 1;
        }
        jArr[1] = jArr[1] + (i16 >>> 29);
        int i19 = 64 - i18;
        if (i16 >= i19) {
            md5Memcpy(this.buffer, bArr, i18, 0, i19);
            md5Transform(this.buffer);
            while (i19 + 63 < i16) {
                md5Memcpy(bArr2, bArr, 0, i19, 64);
                md5Transform(bArr2);
                i19 += 64;
            }
            i18 = 0;
            i17 = i19;
        } else {
            i17 = 0;
        }
        md5Memcpy(this.buffer, bArr, i18, i17, i16 - i17);
    }
}
