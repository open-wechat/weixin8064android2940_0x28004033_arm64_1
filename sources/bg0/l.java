package bg0;

/* loaded from: classes9.dex */
public class l implements uf0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f15327a;

    public l(o oVar) {
        this.f15327a = oVar;
    }

    @Override // uf0.b
    public Object getData() {
        boolean zB = o.b(this.f15327a, 2097152L);
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        oq4.l.g(oa.a.SEARCH);
        return Boolean.valueOf((zB || zIsTeenMode) ? false : true);
    }
}
