package x25;

/* loaded from: classes.dex */
public final class u0 implements ft4.e {

    /* renamed from: a, reason: collision with root package name */
    public final t0 f419648a;

    /* renamed from: b, reason: collision with root package name */
    public final s0 f419649b;

    public u0(t0 operation, s0 retCode) {
        kotlin.jvm.internal.o.g(operation, "operation");
        kotlin.jvm.internal.o.g(retCode, "retCode");
        this.f419648a = operation;
        this.f419649b = retCode;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return this.f419648a == u0Var.f419648a && this.f419649b == u0Var.f419649b;
    }

    public int hashCode() {
        return (this.f419648a.hashCode() * 31) + this.f419649b.hashCode();
    }

    public String toString() {
        return "SelectUserActionResult(operation=" + this.f419648a + ", retCode=" + this.f419649b + ')';
    }
}
