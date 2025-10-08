package ol5;

import java.io.ByteArrayInputStream;
import java.io.IOException;

/* loaded from: classes11.dex */
public class d {

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f320626e;

    /* renamed from: a, reason: collision with root package name */
    public final long[] f320627a = new long[4];

    /* renamed from: b, reason: collision with root package name */
    public final long[] f320628b = new long[2];

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f320629c = new byte[64];

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f320630d = new byte[16];

    static {
        byte[] bArr = new byte[64];
        bArr[0] = -128;
        f320626e = bArr;
    }

    public d() {
        g();
    }

    public static byte[] k(byte[] bArr) {
        return new d().f(bArr);
    }

    public final void a(byte[] bArr, long[] jArr, int i16) {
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

    public final long b(long j16, long j17, long j18, long j19, long j26, long j27, long j28) {
        int i16 = (int) (((j18 & j17) | ((~j17) & j19)) + j26 + j28 + j16);
        return ((i16 >>> ((int) (32 - j27))) | (i16 << ((int) j27))) + j17;
    }

    public final long c(long j16, long j17, long j18, long j19, long j26, long j27, long j28) {
        int i16 = (int) ((((~j19) & j18) | (j17 & j19)) + j26 + j28 + j16);
        return ((i16 >>> ((int) (32 - j27))) | (i16 << ((int) j27))) + j17;
    }

    public final long d(long j16, long j17, long j18, long j19, long j26, long j27, long j28) {
        int i16 = (int) (j16 + ((j18 ^ j17) ^ j19) + j26 + j28);
        return ((i16 >>> ((int) (32 - j27))) | (i16 << ((int) j27))) + j17;
    }

    public final long e(long j16, long j17, long j18, long j19, long j26, long j27, long j28) {
        int i16 = (int) (j16 + (j18 ^ ((~j19) | j17)) + j26 + j28);
        return ((i16 >>> ((int) (32 - j27))) | (i16 << ((int) j27))) + j17;
    }

    public byte[] f(byte[] bArr) throws IOException {
        g();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        long length = bArr.length;
        byte[] bArr2 = new byte[64];
        long[] jArr = this.f320628b;
        long j16 = jArr[0];
        int i16 = ((int) (j16 >>> 3)) & 63;
        long j17 = length << 3;
        long j18 = j16 + j17;
        jArr[0] = j18;
        if (j18 < j17) {
            jArr[1] = jArr[1] + 1;
        }
        jArr[1] = jArr[1] + (length >>> 29);
        int i17 = 64 - i16;
        if (length >= i17) {
            byte[] bArr3 = new byte[i17];
            try {
                byteArrayInputStream.read(bArr3, 0, i17);
                h(this.f320629c, bArr3, i16, 0, i17);
                i(this.f320629c);
                while (i17 + 63 < length) {
                    byteArrayInputStream.read(bArr2);
                    i(bArr2);
                    i17 += 64;
                }
                i16 = 0;
            } catch (Exception unused) {
            }
        } else {
            i17 = 0;
        }
        int i18 = (int) (length - i17);
        byte[] bArr4 = new byte[i18];
        byteArrayInputStream.read(bArr4);
        h(this.f320629c, bArr4, i16, 0, i18);
        byte[] bArr5 = new byte[8];
        a(bArr5, jArr, 8);
        int i19 = ((int) (jArr[0] >>> 3)) & 63;
        j(f320626e, i19 < 56 ? 56 - i19 : 120 - i19);
        j(bArr5, 8);
        long[] jArr2 = this.f320627a;
        byte[] bArr6 = this.f320630d;
        a(bArr6, jArr2, 16);
        return bArr6;
    }

    public final void g() {
        long[] jArr = this.f320628b;
        jArr[0] = 0;
        jArr[1] = 0;
        long[] jArr2 = this.f320627a;
        jArr2[0] = 1732584193;
        jArr2[1] = 4023233417L;
        jArr2[2] = 2562383102L;
        jArr2[3] = 271733878;
    }

    public final void h(byte[] bArr, byte[] bArr2, int i16, int i17, int i18) {
        for (int i19 = 0; i19 < i18; i19++) {
            bArr[i16 + i19] = bArr2[i17 + i19];
        }
    }

    public final void i(byte[] bArr) {
        long[] jArr = this.f320627a;
        long j16 = jArr[0];
        long j17 = jArr[1];
        long j18 = jArr[2];
        long j19 = jArr[3];
        long[] jArr2 = new long[16];
        int i16 = 0;
        int i17 = 0;
        while (i16 < 64) {
            long[] jArr3 = jArr;
            long[] jArr4 = jArr2;
            int i18 = bArr[i16];
            if (i18 < 0) {
                i18 &= 255;
            }
            long j26 = i18;
            int i19 = bArr[i16 + 1];
            if (i19 < 0) {
                i19 &= 255;
            }
            long j27 = j26 | (i19 << 8);
            int i26 = bArr[i16 + 2];
            if (i26 < 0) {
                i26 &= 255;
            }
            long j28 = j27 | (i26 << 16);
            int i27 = bArr[i16 + 3];
            if (i27 < 0) {
                i27 &= 255;
            }
            jArr4[i17] = j28 | (i27 << 24);
            i17++;
            i16 += 4;
            jArr2 = jArr4;
            jArr = jArr3;
        }
        long[] jArr5 = jArr;
        long[] jArr6 = jArr2;
        long jB = b(j16, j17, j18, j19, jArr2[0], 7L, 3614090360L);
        long jB2 = b(j19, jB, j17, j18, jArr6[1], 12L, 3905402710L);
        long jB3 = b(j18, jB2, jB, j17, jArr6[2], 17L, 606105819L);
        long jB4 = b(j17, jB3, jB2, jB, jArr6[3], 22L, 3250441966L);
        long jB5 = b(jB, jB4, jB3, jB2, jArr6[4], 7L, 4118548399L);
        long jB6 = b(jB2, jB5, jB4, jB3, jArr6[5], 12L, 1200080426L);
        long jB7 = b(jB3, jB6, jB5, jB4, jArr6[6], 17L, 2821735955L);
        long jB8 = b(jB4, jB7, jB6, jB5, jArr6[7], 22L, 4249261313L);
        long jB9 = b(jB5, jB8, jB7, jB6, jArr6[8], 7L, 1770035416L);
        long jB10 = b(jB6, jB9, jB8, jB7, jArr6[9], 12L, 2336552879L);
        long jB11 = b(jB7, jB10, jB9, jB8, jArr6[10], 17L, 4294925233L);
        long jB12 = b(jB8, jB11, jB10, jB9, jArr6[11], 22L, 2304563134L);
        long jB13 = b(jB9, jB12, jB11, jB10, jArr6[12], 7L, 1804603682L);
        long jB14 = b(jB10, jB13, jB12, jB11, jArr6[13], 12L, 4254626195L);
        long jB15 = b(jB11, jB14, jB13, jB12, jArr6[14], 17L, 2792965006L);
        long jB16 = b(jB12, jB15, jB14, jB13, jArr6[15], 22L, 1236535329L);
        long jC = c(jB13, jB16, jB15, jB14, jArr6[1], 5L, 4129170786L);
        long jC2 = c(jB14, jC, jB16, jB15, jArr6[6], 9L, 3225465664L);
        long jC3 = c(jB15, jC2, jC, jB16, jArr6[11], 14L, 643717713L);
        long jC4 = c(jB16, jC3, jC2, jC, jArr6[0], 20L, 3921069994L);
        long jC5 = c(jC, jC4, jC3, jC2, jArr6[5], 5L, 3593408605L);
        long jC6 = c(jC2, jC5, jC4, jC3, jArr6[10], 9L, 38016083L);
        long jC7 = c(jC3, jC6, jC5, jC4, jArr6[15], 14L, 3634488961L);
        long jC8 = c(jC4, jC7, jC6, jC5, jArr6[4], 20L, 3889429448L);
        long jC9 = c(jC5, jC8, jC7, jC6, jArr6[9], 5L, 568446438L);
        long jC10 = c(jC6, jC9, jC8, jC7, jArr6[14], 9L, 3275163606L);
        long jC11 = c(jC7, jC10, jC9, jC8, jArr6[3], 14L, 4107603335L);
        long jC12 = c(jC8, jC11, jC10, jC9, jArr6[8], 20L, 1163531501L);
        long jC13 = c(jC9, jC12, jC11, jC10, jArr6[13], 5L, 2850285829L);
        long jC14 = c(jC10, jC13, jC12, jC11, jArr6[2], 9L, 4243563512L);
        long jC15 = c(jC11, jC14, jC13, jC12, jArr6[7], 14L, 1735328473L);
        long jC16 = c(jC12, jC15, jC14, jC13, jArr6[12], 20L, 2368359562L);
        long jD = d(jC13, jC16, jC15, jC14, jArr6[5], 4L, 4294588738L);
        long jD2 = d(jC14, jD, jC16, jC15, jArr6[8], 11L, 2272392833L);
        long jD3 = d(jC15, jD2, jD, jC16, jArr6[11], 16L, 1839030562L);
        long jD4 = d(jC16, jD3, jD2, jD, jArr6[14], 23L, 4259657740L);
        long jD5 = d(jD, jD4, jD3, jD2, jArr6[1], 4L, 2763975236L);
        long jD6 = d(jD2, jD5, jD4, jD3, jArr6[4], 11L, 1272893353L);
        long jD7 = d(jD3, jD6, jD5, jD4, jArr6[7], 16L, 4139469664L);
        long jD8 = d(jD4, jD7, jD6, jD5, jArr6[10], 23L, 3200236656L);
        long jD9 = d(jD5, jD8, jD7, jD6, jArr6[13], 4L, 681279174L);
        long jD10 = d(jD6, jD9, jD8, jD7, jArr6[0], 11L, 3936430074L);
        long jD11 = d(jD7, jD10, jD9, jD8, jArr6[3], 16L, 3572445317L);
        long jD12 = d(jD8, jD11, jD10, jD9, jArr6[6], 23L, 76029189L);
        long jD13 = d(jD9, jD12, jD11, jD10, jArr6[9], 4L, 3654602809L);
        long jD14 = d(jD10, jD13, jD12, jD11, jArr6[12], 11L, 3873151461L);
        long jD15 = d(jD11, jD14, jD13, jD12, jArr6[15], 16L, 530742520L);
        long jD16 = d(jD12, jD15, jD14, jD13, jArr6[2], 23L, 3299628645L);
        long jE = e(jD13, jD16, jD15, jD14, jArr6[0], 6L, 4096336452L);
        long jE2 = e(jD14, jE, jD16, jD15, jArr6[7], 10L, 1126891415L);
        long jE3 = e(jD15, jE2, jE, jD16, jArr6[14], 15L, 2878612391L);
        long jE4 = e(jD16, jE3, jE2, jE, jArr6[5], 21L, 4237533241L);
        long jE5 = e(jE, jE4, jE3, jE2, jArr6[12], 6L, 1700485571L);
        long jE6 = e(jE2, jE5, jE4, jE3, jArr6[3], 10L, 2399980690L);
        long jE7 = e(jE3, jE6, jE5, jE4, jArr6[10], 15L, 4293915773L);
        long jE8 = e(jE4, jE7, jE6, jE5, jArr6[1], 21L, 2240044497L);
        long jE9 = e(jE5, jE8, jE7, jE6, jArr6[8], 6L, 1873313359L);
        long jE10 = e(jE6, jE9, jE8, jE7, jArr6[15], 10L, 4264355552L);
        long jE11 = e(jE7, jE10, jE9, jE8, jArr6[6], 15L, 2734768916L);
        long jE12 = e(jE8, jE11, jE10, jE9, jArr6[13], 21L, 1309151649L);
        long jE13 = e(jE9, jE12, jE11, jE10, jArr6[4], 6L, 4149444226L);
        long jE14 = e(jE10, jE13, jE12, jE11, jArr6[11], 10L, 3174756917L);
        long jE15 = e(jE11, jE14, jE13, jE12, jArr6[2], 15L, 718787259L);
        long jE16 = e(jE12, jE15, jE14, jE13, jArr6[9], 21L, 3951481745L);
        jArr5[0] = jArr5[0] + jE13;
        jArr5[1] = jArr5[1] + jE16;
        jArr5[2] = jArr5[2] + jE15;
        jArr5[3] = jArr5[3] + jE14;
    }

    public final void j(byte[] bArr, int i16) {
        int i17;
        byte[] bArr2 = new byte[64];
        long[] jArr = this.f320628b;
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
            h(this.f320629c, bArr, i18, 0, i19);
            i(this.f320629c);
            while (i19 + 63 < i16) {
                h(bArr2, bArr, 0, i19, 64);
                i(bArr2);
                i19 += 64;
            }
            i18 = 0;
            i17 = i19;
        } else {
            i17 = 0;
        }
        h(this.f320629c, bArr, i18, i17, i16 - i17);
    }
}
