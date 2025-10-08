package n6;

/* loaded from: classes12.dex */
public final class i extends k {

    /* renamed from: a, reason: collision with root package name */
    public final d2.c f309082a;

    public i(d2.c cVar) {
        super(null);
        this.f309082a = cVar;
    }

    @Override // n6.k
    public d2.c a() {
        return this.f309082a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            return kotlin.jvm.internal.o.b(this.f309082a, ((i) obj).f309082a);
        }
        return false;
    }

    public int hashCode() {
        d2.c cVar = this.f309082a;
        if (cVar == null) {
            return 0;
        }
        return cVar.hashCode();
    }

    public String toString() {
        return "Loading(painter=" + this.f309082a + ')';
    }
}
