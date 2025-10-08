package th1;

/* loaded from: classes7.dex */
public final class e2 implements ft4.d {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f364452a;

    /* renamed from: b, reason: collision with root package name */
    public ft4.e f364453b;

    public e2(o0 sortBy, ft4.e eVar, int i16, kotlin.jvm.internal.i iVar) {
        eVar = (i16 & 2) != 0 ? null : eVar;
        kotlin.jvm.internal.o.g(sortBy, "sortBy");
        this.f364452a = sortBy;
        this.f364453b = eVar;
    }

    @Override // ft4.d
    public void a(ft4.e eVar) {
        this.f364453b = eVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) obj;
        return this.f364452a == e2Var.f364452a && kotlin.jvm.internal.o.b(this.f364453b, e2Var.f364453b);
    }

    public int hashCode() {
        int iHashCode = this.f364452a.hashCode() * 31;
        ft4.e eVar = this.f364453b;
        return iHashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    public String toString() {
        return "SortContactListAction(sortBy=" + this.f364452a + ", result=" + this.f364453b + ')';
    }
}
