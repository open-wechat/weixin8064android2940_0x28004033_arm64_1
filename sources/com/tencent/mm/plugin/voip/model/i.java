package com.tencent.mm.plugin.voip.model;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Bundle;
import android.util.Size;
import android.view.Surface;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.rtmp.TXLiveConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedList;
import wq4.nl3;

/* loaded from: classes13.dex */
public class i {
    public static int I;

    /* renamed from: J, reason: collision with root package name */
    public static int f166513J;
    public static final int K;
    public static final int L;
    public static final String[] M;
    public static final int N;
    public String A;
    public final int B;
    public final h C;
    public Surface D;
    public g E;
    public int F;
    public int G;
    public final Size H;

    /* renamed from: a, reason: collision with root package name */
    public int f166514a;

    /* renamed from: b, reason: collision with root package name */
    public int f166515b;

    /* renamed from: c, reason: collision with root package name */
    public String f166516c;

    /* renamed from: d, reason: collision with root package name */
    public final int f166517d;

    /* renamed from: e, reason: collision with root package name */
    public vn.i1 f166518e;

    /* renamed from: f, reason: collision with root package name */
    public MediaFormat f166519f;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f166522i;

    /* renamed from: k, reason: collision with root package name */
    public int f166524k;

    /* renamed from: l, reason: collision with root package name */
    public int f166525l;

    /* renamed from: m, reason: collision with root package name */
    public int f166526m;

    /* renamed from: n, reason: collision with root package name */
    public int f166527n;

    /* renamed from: o, reason: collision with root package name */
    public int f166528o;

    /* renamed from: p, reason: collision with root package name */
    public final int f166529p;

    /* renamed from: q, reason: collision with root package name */
    public int f166530q;

    /* renamed from: r, reason: collision with root package name */
    public int f166531r;

    /* renamed from: u, reason: collision with root package name */
    public x f166534u;

    /* renamed from: v, reason: collision with root package name */
    public int f166535v;

    /* renamed from: w, reason: collision with root package name */
    public int f166536w;

    /* renamed from: x, reason: collision with root package name */
    public int f166537x;

    /* renamed from: y, reason: collision with root package name */
    public int f166538y;

    /* renamed from: z, reason: collision with root package name */
    public int f166539z;

    /* renamed from: g, reason: collision with root package name */
    public int f166520g = 8;

    /* renamed from: h, reason: collision with root package name */
    public int f166521h = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f166523j = 4;

    /* renamed from: s, reason: collision with root package name */
    public long f166532s = 0;

    /* renamed from: t, reason: collision with root package name */
    public g1 f166533t = null;

    static {
        vj0.b.D();
        K = 18;
        L = 19;
        M = new String[]{"OMX.qcom.", "OMX.Exynos.", "OMX.hisi", "OMX.MTK", "OMX.sprd", "c2.exynos", "c2.qti", "c2.mtk", "c2.unisoc", "c2.xring", "c2.ln"};
        N = 25;
    }

    public i(int i16, int i17, int i18, int i19, int i26, String str) {
        this.f166514a = 0;
        this.f166515b = 0;
        this.f166516c = "h264";
        this.f166517d = 12000;
        this.f166522i = false;
        this.f166529p = 1;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        this.f166534u = null;
        this.f166535v = 0;
        this.f166536w = 8;
        this.f166537x = 0;
        this.f166538y = 0;
        this.f166539z = 0;
        this.A = null;
        this.B = v55.c1.f378898a.i(v55.y.RepairerConfig_VOIP_ForceHardEncode_Int, 0);
        this.C = null;
        this.F = 640;
        this.G = 480;
        Size sizeJ = nd4.b0.j();
        this.H = sizeJ;
        this.f166522i = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_voip_ignore2007, 0) == 1;
        this.f166524k = i16;
        this.f166525l = i17;
        this.f166530q = i16;
        this.f166531r = i17;
        if (sizeJ != null) {
            this.f166524k = sizeJ.getWidth();
            this.f166525l = sizeJ.getHeight();
            this.f166530q = sizeJ.getWidth();
            this.f166531r = sizeJ.getHeight();
        }
        this.f166516c = str;
        this.f166526m = i18;
        this.f166527n = i19;
        this.f166528o = i19;
        this.f166529p = i26;
        this.f166517d = 5000;
        I = 0;
        this.C = new h(this);
        this.f166518e = null;
        this.f166536w = 8;
        this.f166535v = 0;
        this.f166537x = 0;
        this.f166514a = 0;
        this.f166515b = 0;
        nl3 nl3Var = new nl3();
        nl3Var.f405738d = 1L;
        nl3Var.f405739e = 24;
        nl3Var.f405740f = 1L;
        nl3Var.f405741g = 24;
        nl3Var.f405742h = 0L;
        nl3Var.f405743i = 0;
        linkedList.add(nl3Var);
        linkedList2.add(0);
        this.f166538y = 0;
        this.f166539z = 0;
    }

    public int a(ByteBuffer byteBuffer, int i16, int i17, int i18, boolean z16) {
        int i19;
        int iVideoGetEncWH;
        g1 g1Var;
        int iC;
        boolean z17 = this.f166522i;
        int i26 = this.f166517d;
        if (this.C.f166501l != 0 || (g1Var = this.f166533t) == null || g1Var.f166478x == null) {
            i19 = 0;
            iVideoGetEncWH = 0;
        } else {
            if (i16 != this.f166530q || i17 != this.f166531r) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "update CapW = " + i16 + ", CapH = " + i17, null);
                this.f166530q = i16;
                this.f166531r = i17;
            }
            iVideoGetEncWH = this.f166533t.f166478x.videoGetEncWH(i16, i17);
            v2protocal v2protocalVar = this.f166533t.f166478x;
            int i27 = v2protocalVar.field_HWEncW;
            int i28 = v2protocalVar.field_HWEncH;
            if (this.B != 0 && nd4.a0.f310379b > 0 && nd4.a0.f310380c > 0) {
                i27 = nd4.a0.f310379b;
                i28 = nd4.a0.f310380c;
            } else if (this.f166524k != i27 || this.f166525l != i28) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "surface update enc size:[%d, %d, %dkbps]", Integer.valueOf(i27), Integer.valueOf(i28), Integer.valueOf(this.f166527n));
            }
            if (this.f166524k != i27 || this.f166525l != i28 || this.f166518e == null || this.f166521h != this.f166520g) {
                b();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "restart encoder! clipWH:" + i16 + "x" + i17 + ", wh:" + this.f166524k + "x" + this.f166525l + ", mCodecTypePrev: " + this.f166521h + ", mCodecType: " + this.f166520g + ", m_br_kbps: " + this.f166527n, null);
                this.f166524k = i27;
                this.f166525l = i28;
                try {
                    iC = c();
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", "mediacodec init error: " + e16.getMessage(), null);
                    j(2003);
                    iC = -2003;
                }
                if (iC >= 0) {
                    this.f166521h = this.f166520g;
                    return 0;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", "mediacodec init failed, stop HW encoding! ret: " + iC, null);
                f();
                return iC;
            }
            i19 = 0;
        }
        vn.i1 i1Var = this.f166518e;
        if (i1Var == null) {
            int i29 = this.f166538y;
            this.f166538y = i29 + 1;
            if (i29 <= 5) {
                return iVideoGetEncWH;
            }
            j(TXLiveConstants.PLAY_EVT_PLAY_END);
            return -2006;
        }
        try {
            this.f166538y = i19;
            ByteBuffer[] byteBufferArrN = i1Var.n();
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int iG = this.f166518e.g(bufferInfo, i26);
            if (iG == -2) {
                MediaFormat mediaFormatO = this.f166518e.o();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "steve: encoder output format changed: " + mediaFormatO, null);
                if (mediaFormatO.containsKey(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE)) {
                    int integer = mediaFormatO.getInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE);
                    double d16 = integer;
                    if (d16 > this.f166527n * 1000 * 1.5d && d16 > this.f166528o * 1000 * 1.5d && integer > 2000000) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", "steve: bitrate NOT match!! real:" + integer + ", target:" + this.f166527n + ", m_br_kbps_prev: " + this.f166528o + ", mBIgnore2007: " + z17, null);
                        if (!z17) {
                            j(TXLiveConstants.PLAY_EVT_PLAY_LOADING);
                            return -2007;
                        }
                        j(12007);
                    }
                }
            }
            while (iG >= 0) {
                ByteBuffer byteBuffer2 = byteBufferArrN[iG];
                int i36 = bufferInfo.size;
                byte[] bArr = new byte[i36];
                byteBuffer2.get(bArr);
                int iH = h(bArr, bufferInfo.flags, i36);
                if (bufferInfo.flags == 2) {
                    if (this.f166535v != 1 && this.f166534u.b(bArr)) {
                        this.f166537x = this.f166534u.f166869a;
                        this.f166536w = 1;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "steve:B-frames exist in High Profile, reset to Baseline!!!,maxAllowedProfile:" + this.f166536w + ", checkCodeForBSlice:" + this.f166537x, null);
                        try {
                            return c();
                        } catch (Exception e17) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", "mediacodec reinit error: " + e17.getMessage(), null);
                            j(TXLiveConstants.PLAY_EVT_PLAY_PROGRESS);
                            return -2005;
                        }
                    }
                    if (iH < 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", "send stream error! ret: ", Integer.valueOf(iH));
                        return iH;
                    }
                } else {
                    if (this.f166535v != 1 && this.f166534u.c(bArr)) {
                        this.f166537x = this.f166534u.f166869a;
                        this.f166536w = 1;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "steve:B-frames exist in High Profile, reset to Baseline!!!,maxAllowedProfile:" + this.f166536w + ", checkCodeForBSlice:" + this.f166537x, null);
                        try {
                            return c();
                        } catch (Exception e18) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", "mediacodec reinit error: " + e18.getMessage(), null);
                            j(TXLiveConstants.PLAY_EVT_PLAY_PROGRESS);
                            return -2005;
                        }
                    }
                    int i37 = bufferInfo.flags;
                    if (i37 != 0 && i37 != 1) {
                        j(TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "steve:unknown frame error!!! type:" + bufferInfo.flags + ", len:" + bufferInfo.size, null);
                        return -2009;
                    }
                    if (iH < 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", "send stream error! ret: ", Integer.valueOf(iH));
                        return iH;
                    }
                    I++;
                }
                iVideoGetEncWH = bufferInfo.flags;
                this.f166518e.s(iG, false);
                iG = this.f166518e.g(bufferInfo, i26);
            }
            return iVideoGetEncWH;
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AvcEncoder", e19, "DoMediaCodecEnc error:" + e19.toString(), new Object[0]);
            j(2004);
            return -2004;
        }
    }

    public void b() {
        v2protocal v2protocalVar;
        g1 g1Var = this.f166533t;
        if (g1Var == null || (v2protocalVar = g1Var.f166478x) == null) {
            return;
        }
        h hVar = this.C;
        if (g1Var != null && v2protocalVar != null) {
            byte[] bArr = hVar.f166505p;
            if (v2protocalVar.setAppCmd(N, bArr, bArr.length) >= 0) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(hVar.f166505p);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                hVar.f166490a = byteBufferWrap.getShort();
                hVar.f166491b = byteBufferWrap.get();
                hVar.f166492c = byteBufferWrap.get();
                hVar.f166493d = byteBufferWrap.get();
                hVar.f166494e = byteBufferWrap.get();
                hVar.f166495f = byteBufferWrap.get();
                hVar.f166496g = byteBufferWrap.get();
                hVar.f166497h = byteBufferWrap.get();
                hVar.f166498i = byteBufferWrap.get();
                hVar.f166499j = byteBufferWrap.get();
                hVar.f166500k = byteBufferWrap.get();
                hVar.f166501l = byteBufferWrap.get();
                hVar.f166502m = byteBufferWrap.get();
                hVar.f166503n = byteBufferWrap.getShort();
                short s16 = byteBufferWrap.getShort();
                hVar.f166504o = s16;
                int i16 = hVar.f166503n;
                byte b16 = hVar.f166499j;
                if (1 == (b16 & 1)) {
                    int i17 = b16 >> 1;
                    if (8 == i17) {
                        this.f166520g = 8;
                        this.f166516c = "video/avc";
                    } else if (4 == i17) {
                        this.f166520g = 4;
                        this.f166516c = "video/hevc";
                    }
                    if (this.f166520g != this.f166521h) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "use hw encoder, ENCODING: " + this.f166516c + ", mCodecType: " + this.f166520g + ", mCodecTypePrev: " + this.f166521h, null);
                        hVar.a();
                    }
                    nd4.a0.f310378a.a(false);
                } else {
                    if (this.f166521h != 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "use soft encoder, ENCODING: " + this.f166516c + ", mCodecType: " + this.f166520g + ", mCodecTypePrev: " + this.f166521h, null);
                        hVar.a();
                    }
                    this.f166521h = 0;
                    nd4.a0.f310378a.a(true);
                }
                int i18 = s16;
                if (!v2protocal.f166767d2) {
                    i18 = s16;
                    if (i16 >= 1280 || s16 >= 1280) {
                        i16 = (((i16 >> 1) + 8) / 16) * 16;
                        i18 = (((s16 >> 1) + 8) / 16) * 16;
                    }
                }
                int i19 = i18;
                if (!v2protocal.f166768e2) {
                    i19 = i18;
                    if (i16 >= 1920 || i18 >= 1920) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AvcEncoder", "error qos param: exp: %dx%d, used: %dx%d", Integer.valueOf(i16), Integer.valueOf(i18), Integer.valueOf(this.F), Integer.valueOf(this.G));
                        i16 = this.F;
                        i19 = this.G;
                    }
                }
                this.F = i16;
                this.G = i19;
                Size size = this.H;
                if (size != null) {
                    this.F = size.getWidth();
                    this.G = size.getHeight();
                }
                if (this.B == 0) {
                    nd4.a0.f310378a.b(this.F, this.G);
                }
            }
        }
        int iMax = hVar.f166490a;
        if (this.f166516c.equalsIgnoreCase("video/avc")) {
            if (!(this.f166535v == 8)) {
                iMax = (int) (iMax * (((Math.max(Math.min(this.f166533t.f166478x.T0, 30), 0) * 1.0d) / 100.0d) + 1.0d));
            }
        }
        if (this.f166527n != iMax) {
            try {
                if (this.f166518e != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("video-bitrate", iMax * 1000);
                    this.f166518e.v(bundle);
                    yc4.v.aa().f269439s = iMax;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", "steve: setRates failed:" + e16, null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "steve[QoS]: Update BR! frameID: " + I + ", prev_br: " + this.f166527n + ", new_br:" + iMax + ", tuneRatio:" + this.f166533t.f166478x.T0, null);
            this.f166527n = iMax;
        }
        if ((1 == hVar.f166502m && I > 0) || I - f166513J >= (hVar.f166492c & 255)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "anlin-test: Force I Frame! frameID: " + I + ", mPrevMakeIMs: " + this.f166532s + ", lMakeIMs: " + jCurrentTimeMillis + ", mPrevIFrameID: " + f166513J + ", cIPeriod: " + (hVar.f166492c & 255) + ", stQoS.cIReqFlag: " + ((int) hVar.f166502m), null);
            if (jCurrentTimeMillis - this.f166532s >= 500) {
                d();
                this.f166532s = jCurrentTimeMillis;
                f166513J = I;
            }
        }
        byte b17 = hVar.f166491b;
        if (b17 != this.f166526m) {
            this.f166526m = b17;
        }
        yc4.v.aa().f269440t = this.f166526m;
        this.f166533t.f166480z.E();
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x024e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int c() {
        /*
            Method dump skipped, instructions count: 1038
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.i.c():int");
    }

    public void d() {
        if (this.f166518e == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", "make I failed, mediaCodec is null!!!!", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "steve: Sync frame request soon! frameID\uff1a " + I, null);
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        try {
            this.f166518e.v(bundle);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", "make I failed, just ignored, exception: " + e16, null);
        }
    }

    public final void e() {
        try {
            nd4.a0 a0Var = nd4.a0.f310378a;
            nd4.a0.f310382e = false;
            if (this.f166518e != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "licaguo, now we call StopEncoder", null);
                this.f166518e.w();
                g gVar = this.E;
                if (gVar != null) {
                    ((vd4.t1) gVar).a(this.D);
                }
                this.f166518e.y();
                this.f166518e.q();
            }
            this.f166518e = null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AvcEncoder", e16, "StopEncoder error:" + e16.toString(), new Object[0]);
        }
    }

    public void f() {
        try {
            e();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", " error:" + e16.toString(), null);
        }
    }

    public final boolean g(MediaCodecInfo mediaCodecInfo, String str, int i16) {
        if (i16 > this.f166536w) {
            return false;
        }
        String name = mediaCodecInfo.getName();
        boolean z16 = false;
        for (String str2 : M) {
            if (name.startsWith(str2)) {
                try {
                    for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : mediaCodecInfo.getCapabilitiesForType(str).profileLevels) {
                        if (codecProfileLevel.profile == i16) {
                            z16 = true;
                        }
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("steve : [");
                        sb6.append(name);
                        sb6.append("] supported profiles:");
                        sb6.append(codecProfileLevel.profile);
                        sb6.append(", maxAllowedProfile: ");
                        sb6.append(this.f166536w);
                        sb6.append(", MIME:");
                        try {
                            sb6.append(str);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", sb6.toString(), null);
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception unused2) {
                }
            }
        }
        return z16;
    }

    public int h(byte[] bArr, int i16, int i17) {
        if (bArr == null || this.f166533t.f166478x == null) {
            return 0;
        }
        int iVideoEncodeToSend = this.f166533t.f166478x.videoEncodeToSend(bArr, i17, this.f166524k, i16, this.f166516c.equalsIgnoreCase("video/hevc") ? L : K);
        if (iVideoEncodeToSend >= 0) {
            this.f166539z = 0;
            return iVideoEncodeToSend;
        }
        d();
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", "licaguo: type = " + i16 + ", length = " + i17 + ", ret = " + iVideoEncodeToSend, null);
        int i18 = this.f166539z;
        this.f166539z = i18 + 1;
        if (i18 <= 5) {
            return 0;
        }
        j(2008);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", "steve: hw send error for 5 times!! send ret = -2008", null);
        return -2008;
    }

    public void i(g1 g1Var) {
        this.f166533t = g1Var;
    }

    public final void j(int i16) {
        if (this.f166516c.equalsIgnoreCase("video/hevc")) {
            this.f166515b = i16;
        } else {
            this.f166514a = i16;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", "ENCODING: " + this.f166516c + ", encoder error, ErrCode: ", Integer.valueOf(i16));
    }

    public final boolean k(MediaCodecInfo mediaCodecInfo, String str, int i16) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        if (!eo.h.c(23)) {
            return false;
        }
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            if (capabilitiesForType == null || (codecProfileLevelArr = capabilitiesForType.profileLevels) == null) {
                return false;
            }
            MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
            codecProfileLevel.level = 0;
            codecProfileLevel.profile = 0;
            int length = codecProfileLevelArr.length;
            int i17 = 0;
            while (true) {
                boolean z16 = true;
                if (i17 >= length) {
                    break;
                }
                MediaCodecInfo.CodecProfileLevel codecProfileLevel2 = codecProfileLevelArr[i17];
                int i18 = codecProfileLevel2.profile;
                int i19 = codecProfileLevel2.level;
                if (!(i18 == 1 || i18 == 2 || i18 == 8)) {
                    z16 = false;
                } else if (i18 >= codecProfileLevel.profile && i19 >= codecProfileLevel.level && i18 <= i16) {
                    codecProfileLevel.profile = i18;
                    codecProfileLevel.level = i19;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "steve : profile: " + i18 + ", level: " + i19 + ", maxProfile: " + i16 + ", isRecognized:" + z16, null);
                i17++;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcEncoder", "best profile: " + codecProfileLevel.profile + ", best level: " + codecProfileLevel.level, null);
            int i26 = codecProfileLevel.profile;
            if (i26 <= 0 || codecProfileLevel.level < 256) {
                return false;
            }
            this.f166519f.setInteger(Scopes.PROFILE, i26);
            this.f166519f.setInteger(oa.b.LEVEL, 256);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AvcEncoder", "trySetProfile error: " + e16.getMessage(), null);
            return false;
        }
    }
}
