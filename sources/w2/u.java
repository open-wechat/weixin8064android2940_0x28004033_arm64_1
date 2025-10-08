package w2;

/* loaded from: classes12.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final t f388609a;

    /* renamed from: b, reason: collision with root package name */
    public final s f388610b;

    public u(t tVar, s sVar) {
        this.f388609a = tVar;
        this.f388610b = sVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.o.b(this.f388610b, uVar.f388610b) && kotlin.jvm.internal.o.b(this.f388609a, uVar.f388609a);
    }

    public int hashCode() {
        t tVar = this.f388609a;
        int iHashCode = (tVar != null ? tVar.hashCode() : 0) * 31;
        s sVar = this.f388610b;
        return iHashCode + (sVar != null ? sVar.hashCode() : 0);
    }

    public String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f388609a + ", paragraphSyle=" + this.f388610b + ')';
    }
}
