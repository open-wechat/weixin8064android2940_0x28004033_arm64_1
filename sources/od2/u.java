package od2;

import qb2.be;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final t f318591a;

    /* renamed from: b, reason: collision with root package name */
    public final be f318592b;

    public u(t type, be beVar) {
        kotlin.jvm.internal.o.g(type, "type");
        this.f318591a = type;
        this.f318592b = beVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f318591a == uVar.f318591a && kotlin.jvm.internal.o.b(this.f318592b, uVar.f318592b);
    }

    public int hashCode() {
        int iHashCode = this.f318591a.hashCode() * 31;
        be beVar = this.f318592b;
        return iHashCode + (beVar == null ? 0 : beVar.hashCode());
    }

    public String toString() {
        return "MusicListItem(type=" + this.f318591a + ", music=" + this.f318592b + ')';
    }
}
