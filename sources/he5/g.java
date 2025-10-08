package he5;

/* loaded from: classes15.dex */
public class g implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final int f260965d;

    /* renamed from: e, reason: collision with root package name */
    public final int f260966e;

    /* renamed from: f, reason: collision with root package name */
    public final int f260967f;

    public g(int i16, int i17, int i18) {
        this.f260965d = i16;
        this.f260966e = i17;
        this.f260967f = i18;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(g gVar) {
        int iF = je5.c.f(this.f260965d, gVar.f260965d);
        if (iF != 0) {
            return iF;
        }
        int iC = je5.c.c(this.f260966e, gVar.f260966e);
        return iC != 0 ? iC : je5.c.c(this.f260967f, gVar.f260967f);
    }

    public boolean equals(Object obj) {
        return (obj instanceof g) && compareTo((g) obj) == 0;
    }

    public int hashCode() {
        return je5.e.a(Integer.valueOf(this.f260965d), Integer.valueOf(this.f260966e), Integer.valueOf(this.f260967f));
    }
}
