package he5;

/* loaded from: classes15.dex */
public class h0 extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final g0 f260974e;

    /* renamed from: f, reason: collision with root package name */
    public final int f260975f;

    /* renamed from: g, reason: collision with root package name */
    public final int f260976g;

    /* renamed from: h, reason: collision with root package name */
    public final int f260977h;

    public h0(int i16, g0 g0Var, int i17, int i18, int i19) {
        super(i16);
        this.f260974e = g0Var;
        this.f260975f = i17;
        this.f260976g = i18;
        this.f260977h = i19;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        h0 h0Var = (h0) obj;
        g0 g0Var = h0Var.f260974e;
        g0 g0Var2 = this.f260974e;
        return g0Var2 != g0Var ? g0Var2.compareTo(g0Var) : je5.c.f(this.f260976g, h0Var.f260976g);
    }
}
