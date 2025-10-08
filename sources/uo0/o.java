package uo0;

/* loaded from: classes6.dex */
public final class o implements qr0.a {

    /* renamed from: a */
    public final /* synthetic */ f0 f374600a;

    public o(f0 f0Var) {
        this.f374600a = f0Var;
    }

    @Override // qr0.a
    public void a(int i16) {
        f0 f0Var = this.f374600a;
        if (i16 == 0) {
            kotlinx.coroutines.l.d(f0Var.getMainScope(), null, null, new m(f0Var, null), 3, null);
        } else {
            if (i16 != 1) {
                return;
            }
            kotlinx.coroutines.l.d(f0Var.getMainScope(), null, null, new n(f0Var, null), 3, null);
        }
    }
}
