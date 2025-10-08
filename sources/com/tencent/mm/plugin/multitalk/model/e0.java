package com.tencent.mm.plugin.multitalk.model;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes13.dex */
public class e0 extends Thread {

    /* renamed from: v, reason: collision with root package name */
    public static byte[] f141112v;

    /* renamed from: w, reason: collision with root package name */
    public static byte[] f141113w;

    /* renamed from: x, reason: collision with root package name */
    public static byte[] f141114x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f141115y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f141116z;

    /* renamed from: e, reason: collision with root package name */
    public Surface f141118e;

    /* renamed from: u, reason: collision with root package name */
    public d0 f141131u;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f141119f = null;

    /* renamed from: h, reason: collision with root package name */
    public boolean f141121h = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f141124n = false;

    /* renamed from: o, reason: collision with root package name */
    public int f141125o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final byte[] f141126p = {0, 0, 0, 1};

    /* renamed from: q, reason: collision with root package name */
    public int f141127q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f141128r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f141129s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f141130t = 0;

    /* renamed from: i, reason: collision with root package name */
    public boolean f141122i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f141123m = true;

    /* renamed from: d, reason: collision with root package name */
    public vn.i1 f141117d = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f141120g = false;

    static {
        vj0.b.D();
        f141112v = null;
        f141113w = null;
        f141114x = null;
        f141115y = 640;
        f141116z = 480;
    }

    public e0(Surface surface) {
        if (surface != null) {
            this.f141118e = surface;
        }
    }

    public int a() {
        this.f141125o++;
        com.tencent.mm.sdk.platformtools.m2.j("MeidaCodec[HWDec]", "[HW]:DecFrmError: I Req mIReqFlag = " + this.f141124n + ", mIsHWDecEnable = " + this.f141122i + ", mHWErrorDecFrmCount = " + this.f141125o, null);
        if (this.f141122i && this.f141125o <= 10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.put((byte) 1);
            this.f141124n = true;
            return 1;
        }
        int i16 = this.f141120g ? 16 : 8;
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(6);
        byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate2.putShort((short) 0);
        byteBufferAllocate2.putShort((short) i16);
        byteBufferAllocate2.putShort((short) 0);
        this.f141122i = false;
        this.f141123m = false;
        this.f141125o = 0;
        com.tencent.mm.sdk.platformtools.m2.j("MeidaCodec[HWDec]", "[HW]: ErrFrm > threshold, end HWDec!!", null);
        return 0;
    }

    public final long b(byte[] bArr) {
        long jC = c(bArr);
        long j16 = (1 + jC) >> 1;
        return jC % 2 == 0 ? -j16 : j16;
    }

    public final long c(byte[] bArr) {
        int i16;
        long j16 = 0;
        long j17 = 0;
        while (true) {
            i16 = this.f141128r;
            if (i16 >= (this.f141127q << 3) || (bArr[i16 >> 3] & (128 >> (i16 & 7))) != 0) {
                break;
            }
            j17++;
            this.f141128r = i16 + 1;
        }
        this.f141128r = i16 + 1;
        for (int i17 = 0; i17 < j17; i17++) {
            j16 <<= 1;
            int i18 = this.f141128r;
            if ((bArr[i18 >> 3] & (128 >> (i18 & 7))) != 0) {
                j16++;
            }
            this.f141128r = i18 + 1;
        }
        return ((1 << ((int) j17)) - 1) + j16;
    }

    public String d(byte[] bArr) {
        String str = "";
        for (byte b16 : bArr) {
            String hexString = Integer.toHexString(b16 & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            str = str + hexString;
        }
        return str;
    }

    public boolean e(byte[] bArr, int i16) {
        this.f141128r = 0;
        f(1L, bArr);
        f(2L, bArr);
        if (f(5L, bArr) != 7) {
            return false;
        }
        long jF = f(8L, bArr);
        f(1L, bArr);
        f(1L, bArr);
        f(1L, bArr);
        f(1L, bArr);
        f(4L, bArr);
        f(8L, bArr);
        c(bArr);
        if (jF == 100 || jF == 110 || jF == 122 || jF == 144) {
            if (c(bArr) == 3) {
                f(1L, bArr);
            }
            c(bArr);
            c(bArr);
            f(1L, bArr);
            long[] jArr = new long[8];
            if (f(1L, bArr) != 0) {
                for (int i17 = 0; i17 < 8; i17++) {
                    jArr[i17] = f(1L, bArr);
                }
            }
        }
        c(bArr);
        long jC = c(bArr);
        if (jC == 0) {
            c(bArr);
        } else if (jC == 1) {
            f(1L, bArr);
            b(bArr);
            b(bArr);
            int iC = (int) c(bArr);
            long[] jArr2 = new long[iC];
            for (int i18 = 0; i18 < iC; i18++) {
                jArr2[i18] = b(bArr);
            }
        }
        c(bArr);
        f(1L, bArr);
        int iC2 = ((int) (c(bArr) + 1)) * 16;
        int iC3 = ((int) (c(bArr) + 1)) * 16;
        com.tencent.mm.sdk.platformtools.m2.j("MeidaCodec[HWDec]", "newWidth[%d], newHeight[%d]", Integer.valueOf(iC2), Integer.valueOf(iC3));
        if (iC2 == this.f141129s && iC3 == this.f141130t) {
            return true;
        }
        this.f141129s = iC2;
        this.f141130t = iC3;
        d0 d0Var = this.f141131u;
        if (d0Var == null) {
            return true;
        }
        b3 b3Var = ((m3) d0Var).f141244a;
        b3Var.f141093g = iC2;
        b3Var.f141094h = iC3;
        return true;
    }

    public final long f(long j16, byte[] bArr) {
        long j17 = 0;
        int i16 = 0;
        while (true) {
            boolean z16 = ((long) i16) < j16;
            int i17 = this.f141128r;
            if (!z16 || !(i17 < (this.f141127q << 3))) {
                return j17;
            }
            j17 <<= 1;
            if ((bArr[i17 >> 3] & (128 >> (i17 & 7))) != 0) {
                j17++;
            }
            this.f141128r = i17 + 1;
            i16++;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws InterruptedException {
        vn.i1 i1Var;
        while (!Thread.interrupted() && this.f141122i) {
            if (this.f141117d != null && this.f141121h && this.f141123m) {
                try {
                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                    int iG = this.f141117d.g(bufferInfo, 10000L);
                    if (iG != -3) {
                        if (iG == -2) {
                            MediaFormat mediaFormatO = this.f141117d.o();
                            com.tencent.mm.sdk.platformtools.m2.j("MeidaCodec[HWDec]", "DECODER_THREAD:: New format : " + mediaFormatO, null);
                            mediaFormatO.getInteger("width");
                            mediaFormatO.getInteger("height");
                        } else if (iG != -1) {
                            if (bufferInfo.size > 0) {
                                System.currentTimeMillis();
                                this.f141117d.s(iG, true);
                                System.currentTimeMillis();
                            } else {
                                this.f141117d.s(iG, false);
                            }
                        }
                    }
                } catch (Exception e16) {
                    this.f141122i = false;
                    a();
                    com.tencent.mm.sdk.platformtools.m2.e("MeidaCodec[HWDec]", " dequeueOutputBuffer/releaseOutputBuffer error:" + e16.toString(), null);
                }
            } else {
                try {
                    Thread.sleep(20L);
                } catch (InterruptedException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MeidaCodec[HWDec]", " error:" + e17.toString(), null);
                }
            }
        }
        if (this.f141122i || (i1Var = this.f141117d) == null) {
            return;
        }
        try {
            i1Var.y();
            this.f141117d.q();
            this.f141117d = null;
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MeidaCodec[HWDec]", " decoder stop  error:" + e18.toString(), null);
        }
    }
}
