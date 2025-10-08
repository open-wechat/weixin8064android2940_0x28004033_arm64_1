package l3;

/* loaded from: classes12.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f295422a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f295423b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f295424c;

    /* renamed from: d, reason: collision with root package name */
    public final h0 f295425d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f295426e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f295427f;

    public g0(boolean z16, boolean z17, boolean z18, h0 securePolicy, boolean z19, boolean z26, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        z17 = (i16 & 2) != 0 ? true : z17;
        z18 = (i16 & 4) != 0 ? true : z18;
        securePolicy = (i16 & 8) != 0 ? h0.Inherit : securePolicy;
        z19 = (i16 & 16) != 0 ? true : z19;
        z26 = (i16 & 32) != 0 ? true : z26;
        kotlin.jvm.internal.o.g(securePolicy, "securePolicy");
        this.f295422a = z16;
        this.f295423b = z17;
        this.f295424c = z18;
        this.f295425d = securePolicy;
        this.f295426e = z19;
        this.f295427f = z26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f295422a == g0Var.f295422a && this.f295423b == g0Var.f295423b && this.f295424c == g0Var.f295424c && this.f295425d == g0Var.f295425d && this.f295426e == g0Var.f295426e && this.f295427f == g0Var.f295427f;
    }

    public int hashCode() {
        boolean z16 = this.f295423b;
        return (((((((((((((Boolean.hashCode(z16) * 31) + Boolean.hashCode(this.f295422a)) * 31) + Boolean.hashCode(z16)) * 31) + Boolean.hashCode(this.f295424c)) * 31) + this.f295425d.hashCode()) * 31) + Boolean.hashCode(this.f295426e)) * 31) + Boolean.hashCode(this.f295427f)) * 31) + Boolean.hashCode(false);
    }
}
