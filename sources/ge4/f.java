package ge4;

/* loaded from: classes5.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final g f237828a;

    /* renamed from: b, reason: collision with root package name */
    public final o f237829b;

    public f(g status, o oVar) {
        kotlin.jvm.internal.o.g(status, "status");
        this.f237828a = status;
        this.f237829b = oVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f237828a == fVar.f237828a && kotlin.jvm.internal.o.b(this.f237829b, fVar.f237829b);
    }

    public int hashCode() {
        int iHashCode = this.f237828a.hashCode() * 31;
        o oVar = this.f237829b;
        return iHashCode + (oVar == null ? 0 : oVar.hashCode());
    }

    public String toString() {
        return "WCCoinSubscribeMemberResult(status=" + this.f237828a + ", data=" + this.f237829b + ')';
    }
}
