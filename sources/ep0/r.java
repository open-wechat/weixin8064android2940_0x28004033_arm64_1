package ep0;

/* loaded from: classes6.dex */
public final class r implements qr0.a {

    /* renamed from: a */
    public final /* synthetic */ g0 f222624a;

    public r(g0 g0Var) {
        this.f222624a = g0Var;
    }

    @Override // qr0.a
    public void a(int i16) {
        g0 g0Var = this.f222624a;
        if (i16 == 0) {
            kotlinx.coroutines.l.d(g0Var.getMainScope(), null, null, new p(g0Var, null), 3, null);
        } else {
            if (i16 != 1) {
                return;
            }
            kotlinx.coroutines.l.d(g0Var.getMainScope(), null, null, new q(g0Var, null), 3, null);
        }
    }
}
