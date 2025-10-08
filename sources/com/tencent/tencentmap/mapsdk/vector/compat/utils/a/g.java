package com.tencent.tencentmap.mapsdk.vector.compat.utils.a;

/* loaded from: classes11.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final double f202003a;

    /* renamed from: b, reason: collision with root package name */
    public final double f202004b;

    /* renamed from: c, reason: collision with root package name */
    public final double f202005c;

    /* renamed from: d, reason: collision with root package name */
    public final double f202006d;

    /* renamed from: e, reason: collision with root package name */
    public final double f202007e;

    /* renamed from: f, reason: collision with root package name */
    public final double f202008f;

    public g(double d16, double d17, double d18, double d19) {
        this.f202003a = d16;
        this.f202004b = d18;
        this.f202005c = d17;
        this.f202006d = d19;
        this.f202007e = (d16 + d17) / 2.0d;
        this.f202008f = (d18 + d19) / 2.0d;
    }

    public boolean a(double d16, double d17) {
        return this.f202003a <= d16 && d16 <= this.f202005c && this.f202004b <= d17 && d17 <= this.f202006d;
    }

    public boolean b(g gVar) {
        return a(gVar.f202003a, gVar.f202005c, gVar.f202004b, gVar.f202006d);
    }

    public boolean a(h hVar) {
        return a(hVar.f202009a, hVar.f202010b);
    }

    public boolean a(double d16, double d17, double d18, double d19) {
        return d16 < this.f202005c && this.f202003a < d17 && d18 < this.f202006d && this.f202004b < d19;
    }

    public boolean a(g gVar) {
        return gVar.f202003a >= this.f202003a && gVar.f202005c <= this.f202005c && gVar.f202004b >= this.f202004b && gVar.f202006d <= this.f202006d;
    }
}
