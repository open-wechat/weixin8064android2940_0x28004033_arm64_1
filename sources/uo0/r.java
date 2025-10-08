package uo0;

/* loaded from: classes6.dex */
public final class r implements qr0.b {

    /* renamed from: a */
    public final /* synthetic */ f0 f374610a;

    public r(f0 f0Var) {
        this.f374610a = f0Var;
    }

    @Override // qr0.b
    public void a(double d16, qr0.s source) {
        kotlin.jvm.internal.o.g(source, "source");
        f0 f0Var = this.f374610a;
        pq0.a0 a0VarF4 = f0Var.f4();
        if (a0VarF4 == null) {
            return;
        }
        int iOrdinal = source.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            kotlinx.coroutines.l.d(f0Var.getMainScope(), null, null, new p(this.f374610a, d16, a0VarF4, null), 3, null);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            kotlinx.coroutines.l.d(f0Var.getMainScope(), null, null, new q(d16, a0VarF4, this.f374610a, null), 3, null);
        }
    }
}
