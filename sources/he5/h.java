package he5;

/* loaded from: classes15.dex */
public final class h extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final f[] f260970e;

    /* renamed from: f, reason: collision with root package name */
    public final f[] f260971f;

    /* renamed from: g, reason: collision with root package name */
    public final g[] f260972g;

    /* renamed from: h, reason: collision with root package name */
    public final g[] f260973h;

    public h(int i16, f[] fVarArr, f[] fVarArr2, g[] gVarArr, g[] gVarArr2) {
        super(i16);
        this.f260970e = fVarArr;
        this.f260971f = fVarArr2;
        this.f260972g = gVarArr;
        this.f260973h = gVarArr2;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(h hVar) {
        int iA = je5.c.a(this.f260970e, hVar.f260970e);
        if (iA != 0) {
            return iA;
        }
        int iA2 = je5.c.a(this.f260971f, hVar.f260971f);
        if (iA2 != 0) {
            return iA2;
        }
        int iA3 = je5.c.a(this.f260972g, hVar.f260972g);
        return iA3 != 0 ? iA3 : je5.c.a(this.f260973h, hVar.f260973h);
    }

    @Override // he5.m0
    public boolean equals(Object obj) {
        return (obj instanceof h) && compareTo((h) obj) == 0;
    }

    @Override // he5.m0
    public int hashCode() {
        return je5.e.a(this.f260970e, this.f260971f, this.f260972g, this.f260973h);
    }
}
