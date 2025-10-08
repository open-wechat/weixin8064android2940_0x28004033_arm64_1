package com.tencent.mm.plugin.multitalk.ilinkservice;

import android.media.MediaFormat;
import android.os.Environment;

/* loaded from: classes13.dex */
public class u {
    public static final String[] A;

    /* renamed from: z, reason: collision with root package name */
    public static int f141000z;

    /* renamed from: a, reason: collision with root package name */
    public int f141001a;

    /* renamed from: b, reason: collision with root package name */
    public final String f141002b;

    /* renamed from: c, reason: collision with root package name */
    public vn.i1 f141003c;

    /* renamed from: d, reason: collision with root package name */
    public MediaFormat f141004d;

    /* renamed from: e, reason: collision with root package name */
    public int f141005e;

    /* renamed from: f, reason: collision with root package name */
    public int f141006f;

    /* renamed from: g, reason: collision with root package name */
    public int f141007g;

    /* renamed from: h, reason: collision with root package name */
    public int f141008h;

    /* renamed from: i, reason: collision with root package name */
    public final int f141009i;

    /* renamed from: n, reason: collision with root package name */
    public int f141014n;

    /* renamed from: o, reason: collision with root package name */
    public int f141015o;

    /* renamed from: p, reason: collision with root package name */
    public byte[] f141016p;

    /* renamed from: q, reason: collision with root package name */
    public long f141017q;

    /* renamed from: r, reason: collision with root package name */
    public long f141018r;

    /* renamed from: t, reason: collision with root package name */
    public int f141020t;

    /* renamed from: u, reason: collision with root package name */
    public int f141021u;

    /* renamed from: v, reason: collision with root package name */
    public int f141022v;

    /* renamed from: w, reason: collision with root package name */
    public int f141023w;

    /* renamed from: x, reason: collision with root package name */
    public final a f141024x;

    /* renamed from: j, reason: collision with root package name */
    public int f141010j = -2;

    /* renamed from: k, reason: collision with root package name */
    public boolean f141011k = false;

    /* renamed from: l, reason: collision with root package name */
    public byte[] f141012l = null;

    /* renamed from: m, reason: collision with root package name */
    public boolean f141013m = false;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.plugin.voip.model.x f141019s = null;

    /* renamed from: y, reason: collision with root package name */
    public int f141025y = 0;

    static {
        Environment.getExternalStorageDirectory().getAbsolutePath();
        A = new String[]{"OMX.qcom.", "OMX.Exynos.", "OMX.hisi", "OMX.MTK", "OMX.sprd", "c2.exynos", "c2.qti", "c2.mtk", "c2.unisoc"};
    }

    public u(int i16, int i17, int i18, int i19, int i26, String str) {
        this.f141002b = "hevc";
        this.f141009i = 1;
        this.f141024x = null;
        this.f141005e = i16;
        this.f141006f = i17;
        this.f141014n = i16;
        this.f141015o = i17;
        this.f141002b = str;
        this.f141007g = i18;
        this.f141008h = i19;
        this.f141009i = i26;
        f141000z = 0;
        this.f141017q = 0L;
        this.f141024x = new a();
        this.f141003c = null;
        this.f141021u = 8;
        this.f141020t = 0;
        this.f141022v = 0;
        this.f141001a = 0;
        this.f141016p = null;
        this.f141023w = 0;
        this.f141018r = 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0202  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a() {
        /*
            Method dump skipped, instructions count: 628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.ilinkservice.u.a():int");
    }

    public final void b() {
        try {
            vn.i1 i1Var = this.f141003c;
            if (i1Var != null) {
                i1Var.y();
                this.f141003c.q();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("ILink[HWEnc]", " error:" + e16.toString(), null);
        }
    }

    public void c(byte[] bArr, int i16, int i17) {
        if (bArr != null) {
            int i18 = this.f141002b.equalsIgnoreCase("video/hevc") ? 19 : 18;
            if (this.f141011k) {
                i18 |= 128;
            }
            g0.f140784c.SendVideoData(bArr, bArr.length, this.f141010j, i16, i18);
        }
    }
}
