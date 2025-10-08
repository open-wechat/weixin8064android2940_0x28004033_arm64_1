package v1;

/* loaded from: classes12.dex */
public final class n extends j {

    /* renamed from: e, reason: collision with root package name */
    public final String f377771e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f377772f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f377773g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String fqName, Object obj, Object obj2, di5.l inspectorInfo, di5.q factory) {
        super(inspectorInfo, factory);
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        kotlin.jvm.internal.o.g(factory, "factory");
        this.f377771e = fqName;
        this.f377772f = obj;
        this.f377773g = obj2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (kotlin.jvm.internal.o.b(this.f377771e, nVar.f377771e) && kotlin.jvm.internal.o.b(this.f377772f, nVar.f377772f) && kotlin.jvm.internal.o.b(this.f377773g, nVar.f377773g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f377771e.hashCode() * 31;
        Object obj = this.f377772f;
        int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Object obj2 = this.f377773g;
        return iHashCode2 + (obj2 != null ? obj2.hashCode() : 0);
    }
}
