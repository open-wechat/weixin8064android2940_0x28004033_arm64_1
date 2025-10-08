package xk1;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f424370a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f424371b;

    public f(String path, boolean z16) {
        kotlin.jvm.internal.o.g(path, "path");
        this.f424370a = path;
        this.f424371b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.o.b(this.f424370a, fVar.f424370a) && this.f424371b == fVar.f424371b;
    }

    public int hashCode() {
        return (this.f424370a.hashCode() * 31) + Boolean.hashCode(this.f424371b);
    }

    public String toString() {
        return "InterceptInfo(path=" + this.f424370a + ", isZip=" + this.f424371b + ')';
    }
}
