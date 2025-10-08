package th1;

/* loaded from: classes7.dex */
public final class f2 implements ft4.d {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f364459a;

    /* renamed from: b, reason: collision with root package name */
    public ft4.e f364460b;

    public f2(boolean z16, ft4.e eVar, int i16, kotlin.jvm.internal.i iVar) {
        eVar = (i16 & 2) != 0 ? null : eVar;
        this.f364459a = z16;
        this.f364460b = eVar;
    }

    @Override // ft4.d
    public void a(ft4.e eVar) {
        this.f364460b = eVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        return this.f364459a == f2Var.f364459a && kotlin.jvm.internal.o.b(this.f364460b, f2Var.f364460b);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f364459a) * 31;
        ft4.e eVar = this.f364460b;
        return iHashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    public String toString() {
        return "ToggleAllSelectAction(selectAll=" + this.f364459a + ", result=" + this.f364460b + ')';
    }
}
