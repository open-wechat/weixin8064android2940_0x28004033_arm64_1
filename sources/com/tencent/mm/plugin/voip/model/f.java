package com.tencent.mm.plugin.voip.model;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes13.dex */
public class f extends Thread {
    public static final int A;
    public static final int B;

    /* renamed from: x, reason: collision with root package name */
    public static byte[] f166420x;

    /* renamed from: y, reason: collision with root package name */
    public static byte[] f166421y;

    /* renamed from: z, reason: collision with root package name */
    public static byte[] f166422z;

    /* renamed from: e, reason: collision with root package name */
    public Surface f166424e;

    /* renamed from: w, reason: collision with root package name */
    public boolean f166439w;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f166425f = null;

    /* renamed from: h, reason: collision with root package name */
    public boolean f166427h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f166428i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f166429m = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f166432p = true;

    /* renamed from: q, reason: collision with root package name */
    public int f166433q = 0;

    /* renamed from: r, reason: collision with root package name */
    public boolean f166434r = false;

    /* renamed from: s, reason: collision with root package name */
    public g1 f166435s = null;

    /* renamed from: t, reason: collision with root package name */
    public final byte[] f166436t = {0, 0, 0, 1};

    /* renamed from: n, reason: collision with root package name */
    public boolean f166430n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f166431o = true;

    /* renamed from: d, reason: collision with root package name */
    public vn.i1 f166423d = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f166426g = false;

    /* renamed from: u, reason: collision with root package name */
    public int f166437u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f166438v = 0;

    static {
        vj0.b.D();
        f166420x = null;
        f166421y = null;
        f166422z = null;
        A = 640;
        B = 480;
    }

    public f(Surface surface) {
        this.f166439w = false;
        this.f166439w = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_voip_setpriority, 0) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcDecoder", "mSetPriorityFlag: " + this.f166439w, null);
        if (surface != null) {
            this.f166424e = surface;
        }
    }

    public int a() {
        this.f166433q++;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcDecoder", "[HW]:DecFrmError: I Req mIReqFlag = " + this.f166432p + ", mIsHWDecEnable = " + this.f166430n + ", mHWErrorDecFrmCount = " + this.f166433q, null);
        if (!this.f166430n || this.f166433q > 64) {
            if (this.f166426g) {
                this.f166427h = true;
                this.f166435s.b(4, true, false);
            } else {
                this.f166428i = true;
                this.f166435s.b(8, true, false);
            }
            if (this.f166427h && this.f166428i) {
                this.f166431o = false;
            }
            if (this.f166426g) {
                this.f166438v |= 64;
            } else {
                this.f166437u |= 64;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcDecoder", "[HW]: ErrFrm > threshold, end HWDec!!", null);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.put((byte) 1);
        this.f166435s.f166478x.setAppCmd(28, byteBufferAllocate.array(), 1);
        this.f166432p = true;
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x021f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int b(byte[] r22, int r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 1035
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.f.b(byte[], int, boolean, boolean):int");
    }

    public void c() {
        if (this.f166423d != null) {
            this.f166429m = false;
        }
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
        return d(bArr).indexOf(d(new byte[]{0, 0, 3}), i16) != -1;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws InterruptedException {
        vn.i1 i1Var;
        while (!Thread.interrupted() && this.f166430n) {
            if (this.f166423d != null && this.f166429m && this.f166431o) {
                try {
                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                    int iG = this.f166423d.g(bufferInfo, 10000L);
                    if (iG != -3) {
                        if (iG == -2) {
                            MediaFormat mediaFormatO = this.f166423d.o();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcDecoder", "DECODER_THREAD:: New format : " + mediaFormatO, null);
                            int integer = mediaFormatO.getInteger("width");
                            int integer2 = mediaFormatO.getInteger("height");
                            if (nd4.b0.f310385b) {
                                if (mediaFormatO.containsKey("crop-left") && mediaFormatO.containsKey("crop-right")) {
                                    integer = (mediaFormatO.getInteger("crop-right") + 1) - mediaFormatO.getInteger("crop-left");
                                }
                                if (mediaFormatO.containsKey("crop-top") && mediaFormatO.containsKey("crop-bottom")) {
                                    integer2 = (mediaFormatO.getInteger("crop-bottom") + 1) - mediaFormatO.getInteger("crop-top");
                                }
                            }
                            g1 g1Var = this.f166435s;
                            if (g1Var != null) {
                                g1Var.U.post(new p0(g1Var, integer2, integer));
                            }
                        } else if (iG != -1) {
                            if (bufferInfo.size > 0) {
                                System.currentTimeMillis();
                                this.f166423d.s(iG, true);
                                System.currentTimeMillis();
                            } else {
                                this.f166423d.s(iG, false);
                            }
                        }
                    }
                } catch (Exception e16) {
                    if (this.f166426g) {
                        this.f166438v |= 128;
                    } else {
                        this.f166437u |= 128;
                    }
                    a();
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcDecoder", " dequeueOutputBuffer/releaseOutputBuffer error:" + e16.toString(), null);
                }
            } else {
                try {
                    Thread.sleep(20L);
                } catch (InterruptedException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcDecoder", " error:" + e17.toString(), null);
                }
            }
        }
        if (this.f166430n || (i1Var = this.f166423d) == null) {
            return;
        }
        try {
            i1Var.y();
            this.f166423d.q();
            this.f166423d = null;
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcDecoder", " decoder stop  error:" + e18.toString(), null);
        }
    }
}
