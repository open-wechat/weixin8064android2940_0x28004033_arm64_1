package kk5;

/* loaded from: classes14.dex */
public final class h2 {

    /* renamed from: a, reason: collision with root package name */
    public final ti5.e2 f291161a;

    /* renamed from: b, reason: collision with root package name */
    public final c0 f291162b;

    public h2(ti5.e2 typeParameter, c0 typeAttr) {
        kotlin.jvm.internal.o.g(typeParameter, "typeParameter");
        kotlin.jvm.internal.o.g(typeAttr, "typeAttr");
        this.f291161a = typeParameter;
        this.f291162b = typeAttr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return kotlin.jvm.internal.o.b(h2Var.f291161a, this.f291161a) && kotlin.jvm.internal.o.b(h2Var.f291162b, this.f291162b);
    }

    public int hashCode() {
        int iHashCode = this.f291161a.hashCode();
        return iHashCode + (iHashCode * 31) + this.f291162b.hashCode();
    }

    public String toString() {
        return "DataToEraseUpperBound(typeParameter=" + this.f291161a + ", typeAttr=" + this.f291162b + ')';
    }
}
