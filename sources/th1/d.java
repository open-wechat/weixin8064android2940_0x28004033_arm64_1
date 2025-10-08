package th1;

/* loaded from: classes7.dex */
public final class d implements ft4.d {

    /* renamed from: a, reason: collision with root package name */
    public final e f364435a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f364436b;

    public d(e event, di5.l lVar) {
        kotlin.jvm.internal.o.g(event, "event");
        this.f364435a = event;
        this.f364436b = lVar;
    }

    @Override // ft4.d
    public void a(ft4.e eVar) {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f364435a == dVar.f364435a && kotlin.jvm.internal.o.b(this.f364436b, dVar.f364436b);
    }

    public int hashCode() {
        int iHashCode = this.f364435a.hashCode() * 31;
        di5.l lVar = this.f364436b;
        return iHashCode + (lVar == null ? 0 : lVar.hashCode());
    }

    public String toString() {
        return "Report28098Action(event=" + this.f364435a + ", extraParam=" + this.f364436b + ')';
    }
}
