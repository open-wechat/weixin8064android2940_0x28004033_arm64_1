package wm4;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f393717a;

    /* renamed from: b, reason: collision with root package name */
    public final String f393718b;

    public d0(long j16, String path) {
        kotlin.jvm.internal.o.g(path, "path");
        this.f393717a = j16;
        this.f393718b = path;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f393717a == d0Var.f393717a && kotlin.jvm.internal.o.b(this.f393718b, d0Var.f393718b);
    }

    public int hashCode() {
        return (Long.hashCode(this.f393717a) * 31) + this.f393718b.hashCode();
    }

    public String toString() {
        return "RunningAnimationInfo(glPtr=" + this.f393717a + ", path=" + this.f393718b + ')';
    }
}
