package v1;

/* loaded from: classes12.dex */
public final class o extends j {

    /* renamed from: e, reason: collision with root package name */
    public final String f377774e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f377775f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f377776g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f377777h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String fqName, Object obj, Object obj2, Object obj3, di5.l inspectorInfo, di5.q factory) {
        super(inspectorInfo, factory);
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        kotlin.jvm.internal.o.g(factory, "factory");
        this.f377774e = fqName;
        this.f377775f = obj;
        this.f377776g = obj2;
        this.f377777h = obj3;
    }

    public boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (kotlin.jvm.internal.o.b(this.f377774e, oVar.f377774e) && kotlin.jvm.internal.o.b(this.f377775f, oVar.f377775f) && kotlin.jvm.internal.o.b(this.f377776g, oVar.f377776g) && kotlin.jvm.internal.o.b(this.f377777h, oVar.f377777h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f377774e.hashCode() * 31;
        Object obj = this.f377775f;
        int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Object obj2 = this.f377776g;
        int iHashCode3 = (iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object obj3 = this.f377777h;
        return iHashCode3 + (obj3 != null ? obj3.hashCode() : 0);
    }
}
