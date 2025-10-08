package he5;

/* loaded from: classes15.dex */
public class j implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final int[] f260989d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f260990e;

    /* renamed from: f, reason: collision with root package name */
    public final int f260991f;

    /* renamed from: g, reason: collision with root package name */
    public final int f260992g;

    public j(int[] iArr, int[] iArr2, int i16, int i17) {
        this.f260989d = iArr;
        this.f260990e = iArr2;
        this.f260991f = i16;
        this.f260992g = i17;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        j jVar = (j) obj;
        int iB = je5.c.b(this.f260989d, jVar.f260989d);
        if (iB != 0) {
            return iB;
        }
        int iB2 = je5.c.b(this.f260990e, jVar.f260990e);
        return iB2 != 0 ? iB2 : je5.c.c(this.f260991f, jVar.f260991f);
    }
}
