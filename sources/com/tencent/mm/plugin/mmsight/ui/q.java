package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public final class q {

    /* renamed from: a */
    public final float f140596a;

    /* renamed from: b */
    public final float f140597b;

    /* renamed from: c */
    public final kotlinx.coroutines.x0 f140598c = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));

    /* renamed from: d */
    public kotlinx.coroutines.q2 f140599d;

    /* renamed from: e */
    public final boolean f140600e;

    /* renamed from: f */
    public float f140601f;

    /* renamed from: g */
    public long f140602g;

    /* renamed from: h */
    public long f140603h;

    /* renamed from: i */
    public float f140604i;

    /* renamed from: j */
    public boolean f140605j;

    /* renamed from: k */
    public a f140606k;

    public q(float f16, float f17) {
        this.f140596a = f16;
        this.f140597b = f17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveProgressHandlerAnimator", "init >> " + f16 + ", " + f17, null);
        if (f17 > 35000.0f) {
            this.f140600e = true;
        }
    }
}
