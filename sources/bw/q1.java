package bw;

/* loaded from: classes5.dex */
public final class q1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f18522a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f18523b;

    public q1(Object obj, Object obj2) {
        this.f18522a = obj;
        this.f18523b = obj2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return kotlin.jvm.internal.o.b(this.f18522a, q1Var.f18522a) && kotlin.jvm.internal.o.b(this.f18523b, q1Var.f18523b);
    }

    public int hashCode() {
        Object obj = this.f18522a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f18523b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "OpResult(status=" + this.f18522a + ", value=" + this.f18523b + ')';
    }
}
