package f73;

/* loaded from: classes5.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f226552a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f226553b;

    /* renamed from: c, reason: collision with root package name */
    public int f226554c;

    /* renamed from: d, reason: collision with root package name */
    public final t0 f226555d;

    public s0(boolean z16, boolean z17, int i16, t0 loadParams) {
        kotlin.jvm.internal.o.g(loadParams, "loadParams");
        this.f226552a = z16;
        this.f226553b = z17;
        this.f226554c = i16;
        this.f226555d = loadParams;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f226552a == s0Var.f226552a && this.f226553b == s0Var.f226553b && this.f226554c == s0Var.f226554c && kotlin.jvm.internal.o.b(this.f226555d, s0Var.f226555d);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f226552a) * 31) + Boolean.hashCode(this.f226553b)) * 31) + Integer.hashCode(this.f226554c)) * 31) + this.f226555d.hashCode();
    }

    public String toString() {
        return "LoadLife(hitPreloadStart=" + this.f226552a + ", hitPreloadComplete=" + this.f226553b + ", loadFailReason=" + this.f226554c + ", loadParams=" + this.f226555d + ')';
    }
}
