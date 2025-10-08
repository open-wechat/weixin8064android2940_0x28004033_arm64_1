package gv;

/* loaded from: classes4.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f256294a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f256295b;

    public j0(String script, di5.l lVar) {
        kotlin.jvm.internal.o.g(script, "script");
        this.f256294a = script;
        this.f256295b = lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return kotlin.jvm.internal.o.b(this.f256294a, j0Var.f256294a) && kotlin.jvm.internal.o.b(this.f256295b, j0Var.f256295b);
    }

    public int hashCode() {
        int iHashCode = this.f256294a.hashCode() * 31;
        di5.l lVar = this.f256295b;
        return iHashCode + (lVar == null ? 0 : lVar.hashCode());
    }

    public String toString() {
        return "PendingJs(script=" + this.f256294a + ", callback=" + this.f256295b + ')';
    }
}
