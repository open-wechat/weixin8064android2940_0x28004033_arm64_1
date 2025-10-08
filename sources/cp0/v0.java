package cp0;

/* loaded from: classes6.dex */
public final class v0 implements qr0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f205070a;

    public v0(i1 i1Var) {
        this.f205070a = i1Var;
    }

    @Override // qr0.a
    public void a(int i16) {
        i1 i1Var = this.f205070a;
        if (i16 == 0) {
            kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new t0(i1Var, null), 3, null);
        } else {
            if (i16 != 1) {
                return;
            }
            kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new u0(i1Var, null), 3, null);
        }
    }
}
