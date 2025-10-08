package j52;

/* loaded from: classes.dex */
public final class x4 implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ d5 f277303a;

    public x4(d5 d5Var) {
        this.f277303a = d5Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        d5 d5Var = this.f277303a;
        d5.B3(d5Var, z16);
        if (z16) {
            return;
        }
        vc2.b.k0(d5Var.f276968n, 2, 0L, new r4(d5Var), 2, null);
    }
}
