package he5;

/* loaded from: classes15.dex */
public class k implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final int f260993d;

    /* renamed from: e, reason: collision with root package name */
    public final int f260994e;

    /* renamed from: f, reason: collision with root package name */
    public final int f260995f;

    public k(int i16, int i17, int i18) {
        this.f260993d = i16;
        this.f260994e = i17;
        this.f260995f = i18;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        k kVar = (k) obj;
        int iC = je5.c.c(this.f260993d, kVar.f260993d);
        if (iC != 0) {
            return iC;
        }
        int iC2 = je5.c.c(this.f260994e, kVar.f260994e);
        return iC2 != 0 ? iC2 : je5.c.c(this.f260995f, kVar.f260995f);
    }
}
