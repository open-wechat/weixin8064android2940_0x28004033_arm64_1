package he5;

/* loaded from: classes15.dex */
public final class k0 extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final int f260996e;

    /* renamed from: f, reason: collision with root package name */
    public final int f260997f;

    /* renamed from: g, reason: collision with root package name */
    public final int f260998g;

    public k0(int i16, int i17, int i18, int i19) {
        super(i16);
        this.f260996e = i17;
        this.f260997f = i18;
        this.f260998g = i19;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(k0 k0Var) {
        int iF = je5.c.f(this.f260996e, k0Var.f260996e);
        if (iF != 0) {
            return iF;
        }
        int iF2 = je5.c.f(this.f260997f, k0Var.f260997f);
        return iF2 != 0 ? iF2 : je5.c.c(this.f260998g, k0Var.f260998g);
    }

    @Override // he5.m0
    public boolean equals(Object obj) {
        return (obj instanceof k0) && compareTo((k0) obj) == 0;
    }

    @Override // he5.m0
    public int hashCode() {
        return je5.e.a(Integer.valueOf(this.f260996e), Integer.valueOf(this.f260997f), Integer.valueOf(this.f260998g));
    }
}
