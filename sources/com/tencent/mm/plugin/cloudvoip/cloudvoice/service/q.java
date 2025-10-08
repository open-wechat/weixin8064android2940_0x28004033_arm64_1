package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.media.MediaFormat;
import android.os.Environment;

/* loaded from: classes13.dex */
public class q {
    public static final int A;
    public static final int B;
    public static final String[] C;

    /* renamed from: z, reason: collision with root package name */
    public static int f90607z;

    /* renamed from: a, reason: collision with root package name */
    public int f90608a;

    /* renamed from: b, reason: collision with root package name */
    public final String f90609b;

    /* renamed from: c, reason: collision with root package name */
    public vn.i1 f90610c;

    /* renamed from: d, reason: collision with root package name */
    public MediaFormat f90611d;

    /* renamed from: e, reason: collision with root package name */
    public int f90612e;

    /* renamed from: f, reason: collision with root package name */
    public int f90613f;

    /* renamed from: g, reason: collision with root package name */
    public int f90614g;

    /* renamed from: h, reason: collision with root package name */
    public int f90615h;

    /* renamed from: i, reason: collision with root package name */
    public final int f90616i;

    /* renamed from: n, reason: collision with root package name */
    public int f90621n;

    /* renamed from: o, reason: collision with root package name */
    public int f90622o;

    /* renamed from: p, reason: collision with root package name */
    public byte[] f90623p;

    /* renamed from: q, reason: collision with root package name */
    public long f90624q;

    /* renamed from: r, reason: collision with root package name */
    public long f90625r;

    /* renamed from: t, reason: collision with root package name */
    public int f90627t;

    /* renamed from: u, reason: collision with root package name */
    public int f90628u;

    /* renamed from: v, reason: collision with root package name */
    public int f90629v;

    /* renamed from: w, reason: collision with root package name */
    public int f90630w;

    /* renamed from: x, reason: collision with root package name */
    public final a f90631x;

    /* renamed from: j, reason: collision with root package name */
    public int f90617j = -2;

    /* renamed from: k, reason: collision with root package name */
    public boolean f90618k = false;

    /* renamed from: l, reason: collision with root package name */
    public byte[] f90619l = null;

    /* renamed from: m, reason: collision with root package name */
    public boolean f90620m = false;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.plugin.voip.model.x f90626s = null;

    /* renamed from: y, reason: collision with root package name */
    public int f90632y = 0;

    static {
        Environment.getExternalStorageDirectory().getAbsolutePath();
        A = 18;
        B = 19;
        C = new String[]{"OMX.qcom.", "OMX.Exynos.", "OMX.hisi", "OMX.MTK", "OMX.sprd", "c2.exynos", "c2.qti", "c2.mtk", "c2.unisoc"};
    }

    public q(int i16, int i17, int i18, int i19, int i26, String str) {
        this.f90609b = "hevc";
        this.f90616i = 1;
        this.f90631x = null;
        this.f90612e = i16;
        this.f90613f = i17;
        this.f90621n = i16;
        this.f90622o = i17;
        this.f90609b = str;
        this.f90614g = i18;
        this.f90615h = i19;
        this.f90616i = i26;
        f90607z = 0;
        this.f90624q = 0L;
        this.f90631x = new a();
        this.f90610c = null;
        this.f90628u = 8;
        this.f90627t = 0;
        this.f90629v = 0;
        this.f90608a = 0;
        this.f90623p = null;
        this.f90630w = 0;
        this.f90625r = 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a() {
        /*
            Method dump skipped, instructions count: 629
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.cloudvoip.cloudvoice.service.q.a():int");
    }

    public final void b() {
        try {
            vn.i1 i1Var = this.f90610c;
            if (i1Var != null) {
                i1Var.y();
                this.f90610c.q();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("OpenVoice[HWEnc]", " error:" + e16.toString(), null);
        }
    }

    public void c(byte[] bArr, int i16, int i17) {
        if (bArr != null) {
            int i18 = this.f90609b.equalsIgnoreCase("video/hevc") ? B : A;
            if (this.f90618k) {
                i18 |= 128;
            }
            g0.f90470c.SendVideoData(bArr, bArr.length, this.f90617j, i16, i18);
        }
    }
}
