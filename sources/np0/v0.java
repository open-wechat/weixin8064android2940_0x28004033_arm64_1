package np0;

/* loaded from: classes6.dex */
public final class v0 implements qr0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j2 f313229a;

    public v0(j2 j2Var) {
        this.f313229a = j2Var;
    }

    @Override // qr0.a
    public void a(int i16) {
        j2 j2Var = this.f313229a;
        if (i16 == 0) {
            kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new t0(j2Var, null), 3, null);
        } else {
            if (i16 != 1) {
                return;
            }
            kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new u0(j2Var, null), 3, null);
        }
    }
}
