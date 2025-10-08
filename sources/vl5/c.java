package vl5;

import com.tencent.mm.plugin.appbrand.jsapi.u5;

/* loaded from: classes14.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final bm5.o f384428d;

    /* renamed from: e, reason: collision with root package name */
    public static final bm5.o f384429e;

    /* renamed from: f, reason: collision with root package name */
    public static final bm5.o f384430f;

    /* renamed from: g, reason: collision with root package name */
    public static final bm5.o f384431g;

    /* renamed from: h, reason: collision with root package name */
    public static final bm5.o f384432h;

    /* renamed from: i, reason: collision with root package name */
    public static final bm5.o f384433i;

    /* renamed from: a, reason: collision with root package name */
    public final bm5.o f384434a;

    /* renamed from: b, reason: collision with root package name */
    public final bm5.o f384435b;

    /* renamed from: c, reason: collision with root package name */
    public final int f384436c;

    static {
        bm5.n nVar = bm5.o.f17068h;
        f384428d = nVar.a(":");
        f384429e = nVar.a(":status");
        f384430f = nVar.a(":method");
        f384431g = nVar.a(":path");
        f384432h = nVar.a(":scheme");
        f384433i = nVar.a(":authority");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(String str, String str2) {
        bm5.n nVar = bm5.o.f17068h;
        this(nVar.a(str), nVar.a(str2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f384434a.equals(cVar.f384434a) && this.f384435b.equals(cVar.f384435b);
    }

    public int hashCode() {
        return ((u5.CTRL_INDEX + this.f384434a.hashCode()) * 31) + this.f384435b.hashCode();
    }

    public String toString() {
        return ql5.e.j("%s: %s", this.f384434a.t(), this.f384435b.t());
    }

    public c(bm5.o oVar, String str) {
        this(oVar, bm5.o.f17068h.a(str));
    }

    public c(bm5.o oVar, bm5.o oVar2) {
        this.f384434a = oVar;
        this.f384435b = oVar2;
        this.f384436c = oVar.l() + 32 + oVar2.l();
    }
}
