package th1;

import java.util.List;

/* loaded from: classes7.dex */
public final class a implements ft4.d {

    /* renamed from: a, reason: collision with root package name */
    public final List f364401a;

    /* renamed from: b, reason: collision with root package name */
    public ft4.e f364402b;

    public a(List contactList, ft4.e eVar, int i16, kotlin.jvm.internal.i iVar) {
        eVar = (i16 & 2) != 0 ? null : eVar;
        kotlin.jvm.internal.o.g(contactList, "contactList");
        this.f364401a = contactList;
        this.f364402b = eVar;
    }

    @Override // ft4.d
    public void a(ft4.e eVar) {
        this.f364402b = eVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f364401a, aVar.f364401a) && kotlin.jvm.internal.o.b(this.f364402b, aVar.f364402b);
    }

    public int hashCode() {
        int iHashCode = this.f364401a.hashCode() * 31;
        ft4.e eVar = this.f364402b;
        return iHashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    public String toString() {
        return "DataSourceInitializedAction(contactList=" + this.f364401a + ", result=" + this.f364402b + ')';
    }
}
