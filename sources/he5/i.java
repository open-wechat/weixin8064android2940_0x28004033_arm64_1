package he5;

/* loaded from: classes15.dex */
public final class i extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final int f260978e;

    /* renamed from: f, reason: collision with root package name */
    public final int f260979f;

    /* renamed from: g, reason: collision with root package name */
    public final int f260980g;

    /* renamed from: h, reason: collision with root package name */
    public final int f260981h;

    /* renamed from: i, reason: collision with root package name */
    public final int f260982i;

    /* renamed from: m, reason: collision with root package name */
    public final int f260983m;

    /* renamed from: n, reason: collision with root package name */
    public final int f260984n;

    /* renamed from: o, reason: collision with root package name */
    public final int f260985o;

    public i(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36) {
        super(i16);
        this.f260978e = i17;
        this.f260979f = i18;
        this.f260980g = i19;
        this.f260981h = i26;
        this.f260982i = i27;
        this.f260983m = i28;
        this.f260984n = i29;
        this.f260985o = i36;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        int iF = je5.c.f(this.f260978e, iVar.f260978e);
        if (iF != 0) {
            return iF;
        }
        int iC = je5.c.c(this.f260979f, iVar.f260979f);
        if (iC != 0) {
            return iC;
        }
        int iF2 = je5.c.f(this.f260980g, iVar.f260980g);
        if (iF2 != 0) {
            return iF2;
        }
        int iC2 = je5.c.c(this.f260981h, iVar.f260981h);
        if (iC2 != 0) {
            return iC2;
        }
        int iF3 = je5.c.f(this.f260982i, iVar.f260982i);
        if (iF3 != 0) {
            return iF3;
        }
        int iC3 = je5.c.c(this.f260983m, iVar.f260983m);
        if (iC3 != 0) {
            return iC3;
        }
        int iC4 = je5.c.c(this.f260984n, iVar.f260984n);
        return iC4 != 0 ? iC4 : je5.c.c(this.f260985o, iVar.f260985o);
    }

    @Override // he5.m0
    public boolean equals(Object obj) {
        return (obj instanceof i) && compareTo((i) obj) == 0;
    }

    @Override // he5.m0
    public int hashCode() {
        return je5.e.a(Integer.valueOf(this.f260978e), Integer.valueOf(this.f260979f), Integer.valueOf(this.f260980g), Integer.valueOf(this.f260981h), Integer.valueOf(this.f260982i), Integer.valueOf(this.f260983m), Integer.valueOf(this.f260984n), Integer.valueOf(this.f260985o));
    }
}
