package sz0;

/* loaded from: classes.dex */
public class g1 implements at4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f359735d;

    public g1(m1 m1Var) {
        this.f359735d = m1Var;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        zz0.c cVar = (zz0.c) obj;
        if (cVar.f448312a == zz0.b.f448310e) {
            int i16 = cVar.f448313b;
            m1 m1Var = this.f359735d;
            if (i16 != 1) {
                m1Var.f359760o = null;
            } else {
                m1Var.f359760o = cVar.f448315d;
                m1Var.c();
            }
        }
    }
}
