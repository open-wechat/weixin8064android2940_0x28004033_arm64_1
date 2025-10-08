package wm4;

/* loaded from: classes.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f393679a;

    /* renamed from: b, reason: collision with root package name */
    public final String f393680b;

    public a1(long j16, String path) {
        kotlin.jvm.internal.o.g(path, "path");
        this.f393679a = j16;
        this.f393680b = path;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        return this.f393679a == a1Var.f393679a && kotlin.jvm.internal.o.b(this.f393680b, a1Var.f393680b);
    }

    public int hashCode() {
        return (Long.hashCode(this.f393679a) * 31) + this.f393680b.hashCode();
    }

    public String toString() {
        return "RunningAnimationInfo(glPtr=" + this.f393679a + ", path=" + this.f393680b + ')';
    }
}
