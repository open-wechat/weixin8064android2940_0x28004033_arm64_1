package th1;

/* loaded from: classes7.dex */
public final class g2 implements ft4.d {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f364467a;

    /* renamed from: b, reason: collision with root package name */
    public final z f364468b;

    /* renamed from: c, reason: collision with root package name */
    public ft4.e f364469c;

    public g2(boolean z16, z item, ft4.e eVar, int i16, kotlin.jvm.internal.i iVar) {
        eVar = (i16 & 4) != 0 ? null : eVar;
        kotlin.jvm.internal.o.g(item, "item");
        this.f364467a = z16;
        this.f364468b = item;
        this.f364469c = eVar;
    }

    @Override // ft4.d
    public void a(ft4.e eVar) {
        this.f364469c = eVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g2)) {
            return false;
        }
        g2 g2Var = (g2) obj;
        return this.f364467a == g2Var.f364467a && kotlin.jvm.internal.o.b(this.f364468b, g2Var.f364468b) && kotlin.jvm.internal.o.b(this.f364469c, g2Var.f364469c);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.f364467a) * 31) + this.f364468b.hashCode()) * 31;
        ft4.e eVar = this.f364469c;
        return iHashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    public String toString() {
        return "ToggleSelectAction(switchToSelect=" + this.f364467a + ", item=" + this.f364468b + ", result=" + this.f364469c + ')';
    }
}
