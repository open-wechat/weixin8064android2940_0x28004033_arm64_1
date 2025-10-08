package he5;

/* loaded from: classes15.dex */
public final class i0 extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final int f260986e;

    /* renamed from: f, reason: collision with root package name */
    public final int f260987f;

    /* renamed from: g, reason: collision with root package name */
    public final int f260988g;

    public i0(int i16, int i17, int i18, int i19) {
        super(i16);
        this.f260986e = i17;
        this.f260987f = i18;
        this.f260988g = i19;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(i0 i0Var) {
        int i16 = i0Var.f260986e;
        int i17 = this.f260986e;
        if (i17 != i16) {
            return je5.c.f(i17, i16);
        }
        int i18 = this.f260988g;
        int i19 = i0Var.f260988g;
        return i18 != i19 ? je5.c.f(i18, i19) : je5.c.f(this.f260987f, i0Var.f260987f);
    }

    @Override // he5.m0
    public boolean equals(Object obj) {
        return (obj instanceof i0) && compareTo((i0) obj) == 0;
    }

    @Override // he5.m0
    public int hashCode() {
        return je5.e.a(Integer.valueOf(this.f260986e), Integer.valueOf(this.f260987f), Integer.valueOf(this.f260988g));
    }
}
