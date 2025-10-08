package x0;

/* loaded from: classes12.dex */
public final class z1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f419053a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f419054b;

    /* renamed from: c, reason: collision with root package name */
    public final z0.d2 f419055c;

    public z1(long j16, boolean z16, z0.d2 d2Var, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 1) != 0 ? a2.a0.c(4284900966L) : j16;
        z16 = (i16 & 2) != 0 ? false : z16;
        d2Var = (i16 & 4) != 0 ? z0.a2.b(0.0f, 0.0f, 3, null) : d2Var;
        this.f419053a = j16;
        this.f419054b = z16;
        this.f419055c = d2Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(z1.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.compose.foundation.gestures.OverScrollConfiguration");
        }
        z1 z1Var = (z1) obj;
        return a2.y.c(this.f419053a, z1Var.f419053a) && this.f419054b == z1Var.f419054b && kotlin.jvm.internal.o.b(this.f419055c, z1Var.f419055c);
    }

    public int hashCode() {
        int i16 = a2.y.f778k;
        return (((Long.hashCode(this.f419053a) * 31) + Boolean.hashCode(this.f419054b)) * 31) + this.f419055c.hashCode();
    }

    public String toString() {
        return "OverScrollConfiguration(glowColor=" + ((Object) a2.y.i(this.f419053a)) + ", forceShowAlways=" + this.f419054b + ", drawPadding=" + this.f419055c + ')';
    }
}
