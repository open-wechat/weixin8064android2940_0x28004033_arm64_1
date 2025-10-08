package he5;

/* loaded from: classes15.dex */
public final class l extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final int f260999e;

    /* renamed from: f, reason: collision with root package name */
    public final int f261000f;

    /* renamed from: g, reason: collision with root package name */
    public final int f261001g;

    /* renamed from: h, reason: collision with root package name */
    public final int f261002h;

    /* renamed from: i, reason: collision with root package name */
    public final short[] f261003i;

    /* renamed from: m, reason: collision with root package name */
    public final k[] f261004m;

    /* renamed from: n, reason: collision with root package name */
    public final j[] f261005n;

    public l(int i16, int i17, int i18, int i19, int i26, short[] sArr, k[] kVarArr, j[] jVarArr) {
        super(i16);
        this.f260999e = i17;
        this.f261000f = i18;
        this.f261001g = i19;
        this.f261002h = i26;
        this.f261003i = sArr;
        this.f261004m = kVarArr;
        this.f261005n = jVarArr;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        int iC = je5.c.c(this.f260999e, lVar.f260999e);
        if (iC != 0) {
            return iC;
        }
        int iC2 = je5.c.c(this.f261000f, lVar.f261000f);
        if (iC2 != 0) {
            return iC2;
        }
        int iC3 = je5.c.c(this.f261001g, lVar.f261001g);
        if (iC3 != 0) {
            return iC3;
        }
        int iC4 = je5.c.c(this.f261002h, lVar.f261002h);
        if (iC4 != 0) {
            return iC4;
        }
        int iE = je5.c.e(this.f261003i, lVar.f261003i);
        if (iE != 0) {
            return iE;
        }
        int iA = je5.c.a(this.f261004m, lVar.f261004m);
        return iA != 0 ? iA : je5.c.a(this.f261005n, lVar.f261005n);
    }

    @Override // he5.m0
    public boolean equals(Object obj) {
        return (obj instanceof l) && compareTo((l) obj) == 0;
    }

    @Override // he5.m0
    public int hashCode() {
        return je5.e.a(Integer.valueOf(this.f260999e), Integer.valueOf(this.f261000f), Integer.valueOf(this.f261001g), Integer.valueOf(this.f261002h), this.f261003i, this.f261004m, this.f261005n);
    }
}
