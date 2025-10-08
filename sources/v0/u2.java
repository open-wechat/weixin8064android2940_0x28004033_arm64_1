package v0;

/* loaded from: classes12.dex */
public final class u2 implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f377631a;

    /* renamed from: b, reason: collision with root package name */
    public final int f377632b;

    /* renamed from: c, reason: collision with root package name */
    public final g0 f377633c;

    public u2(int i16, int i17, g0 easing) {
        kotlin.jvm.internal.o.g(easing, "easing");
        this.f377631a = i16;
        this.f377632b = i17;
        this.f377633c = easing;
    }

    @Override // v0.o
    public q3 a(v2 converter) {
        kotlin.jvm.internal.o.g(converter, "converter");
        return new d4(this.f377631a, this.f377632b, this.f377633c);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u2)) {
            return false;
        }
        u2 u2Var = (u2) obj;
        return u2Var.f377631a == this.f377631a && u2Var.f377632b == this.f377632b && kotlin.jvm.internal.o.b(u2Var.f377633c, this.f377633c);
    }

    public int hashCode() {
        return (((this.f377631a * 31) + this.f377633c.hashCode()) * 31) + this.f377632b;
    }

    @Override // v0.f0, v0.o
    public w3 a(v2 converter) {
        kotlin.jvm.internal.o.g(converter, "converter");
        return new d4(this.f377631a, this.f377632b, this.f377633c);
    }

    public /* synthetic */ u2(int i16, int i17, g0 g0Var, int i18, kotlin.jvm.internal.i iVar) {
        this((i18 & 1) != 0 ? 300 : i16, (i18 & 2) != 0 ? 0 : i17, (i18 & 4) != 0 ? i0.f377475a : g0Var);
    }
}
