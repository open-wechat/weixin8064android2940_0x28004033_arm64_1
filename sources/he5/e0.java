package he5;

/* loaded from: classes15.dex */
public final class e0 extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final int f260960e;

    /* renamed from: f, reason: collision with root package name */
    public final int f260961f;

    /* renamed from: g, reason: collision with root package name */
    public final int f260962g;

    public e0(int i16, int i17, int i18, int i19) {
        super(i16);
        this.f260960e = i17;
        this.f260961f = i18;
        this.f260962g = i19;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(e0 e0Var) {
        int i16 = e0Var.f260960e;
        int i17 = this.f260960e;
        if (i17 != i16) {
            return je5.c.f(i17, i16);
        }
        int i18 = this.f260962g;
        int i19 = e0Var.f260962g;
        return i18 != i19 ? je5.c.f(i18, i19) : je5.c.f(this.f260961f, e0Var.f260961f);
    }

    @Override // he5.m0
    public boolean equals(Object obj) {
        return (obj instanceof e0) && compareTo((e0) obj) == 0;
    }

    @Override // he5.m0
    public int hashCode() {
        return je5.e.a(Integer.valueOf(this.f260960e), Integer.valueOf(this.f260961f), Integer.valueOf(this.f260962g));
    }
}
