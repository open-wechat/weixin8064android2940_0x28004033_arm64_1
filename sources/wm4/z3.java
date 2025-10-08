package wm4;

/* loaded from: classes3.dex */
public final class z3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f393982a;

    /* renamed from: b, reason: collision with root package name */
    public final long f393983b;

    /* renamed from: c, reason: collision with root package name */
    public int f393984c;

    public z3(String path, long j16, int i16) {
        kotlin.jvm.internal.o.g(path, "path");
        this.f393982a = path;
        this.f393983b = j16;
        this.f393984c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3)) {
            return false;
        }
        z3 z3Var = (z3) obj;
        return kotlin.jvm.internal.o.b(this.f393982a, z3Var.f393982a) && this.f393983b == z3Var.f393983b && this.f393984c == z3Var.f393984c;
    }

    public int hashCode() {
        return (((this.f393982a.hashCode() * 31) + Long.hashCode(this.f393983b)) * 31) + Integer.hashCode(this.f393984c);
    }

    public String toString() {
        return "EffectRunningData(path=" + this.f393982a + ", ptr=" + this.f393983b + ", rate=" + this.f393984c + ')';
    }
}
