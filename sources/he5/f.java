package he5;

/* loaded from: classes15.dex */
public class f implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final int f260963d;

    /* renamed from: e, reason: collision with root package name */
    public final int f260964e;

    public f(int i16, int i17) {
        this.f260963d = i16;
        this.f260964e = i17;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        f fVar = (f) obj;
        int iF = je5.c.f(this.f260963d, fVar.f260963d);
        return iF != 0 ? iF : je5.c.c(this.f260964e, fVar.f260964e);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        int iF = je5.c.f(this.f260963d, fVar.f260963d);
        if (iF == 0) {
            iF = je5.c.c(this.f260964e, fVar.f260964e);
        }
        return iF == 0;
    }

    public int hashCode() {
        return je5.e.a(Integer.valueOf(this.f260963d), Integer.valueOf(this.f260964e));
    }
}
