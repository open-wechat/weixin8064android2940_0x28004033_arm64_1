package com.tencent.mapsdk.internal;

/* loaded from: classes11.dex */
public final class ft {

    /* renamed from: a, reason: collision with root package name */
    public final double f30899a;

    /* renamed from: b, reason: collision with root package name */
    public final double f30900b;

    /* renamed from: c, reason: collision with root package name */
    public final double f30901c;

    /* renamed from: d, reason: collision with root package name */
    public final double f30902d;

    /* renamed from: e, reason: collision with root package name */
    public final double f30903e;

    /* renamed from: f, reason: collision with root package name */
    public final double f30904f;

    public ft(double d16, double d17, double d18, double d19) {
        this.f30899a = d16;
        this.f30900b = d18;
        this.f30901c = d17;
        this.f30902d = d19;
        this.f30903e = (d16 + d17) / 2.0d;
        this.f30904f = (d18 + d19) / 2.0d;
    }

    private boolean b(ft ftVar) {
        return ftVar.f30899a >= this.f30899a && ftVar.f30901c <= this.f30901c && ftVar.f30900b >= this.f30900b && ftVar.f30902d <= this.f30902d;
    }

    public final boolean a(double d16, double d17) {
        return this.f30899a <= d16 && d16 <= this.f30901c && this.f30900b <= d17 && d17 <= this.f30902d;
    }

    public final String toString() {
        return "Bounds{minX=" + this.f30899a + ", minY=" + this.f30900b + ", maxX=" + this.f30901c + ", maxY=" + this.f30902d + '}';
    }

    private boolean a(fu fuVar) {
        return a(fuVar.f30905a, fuVar.f30906b);
    }

    private boolean a(double d16, double d17, double d18, double d19) {
        return d16 < this.f30901c && this.f30899a < d17 && d18 < this.f30902d && this.f30900b < d19;
    }

    public final boolean a(ft ftVar) {
        return a(ftVar.f30899a, ftVar.f30901c, ftVar.f30900b, ftVar.f30902d);
    }
}
