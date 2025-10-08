package rg2;

/* loaded from: classes9.dex */
public final class h0 implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1 f345706a;

    public h0(z1 z1Var) {
        this.f345706a = z1Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
        z1 z1Var = this.f345706a;
        if (z16) {
            z1Var.v(true, "rv-auto-refresh", true);
        } else {
            z1Var.v(true, "rv-refresh", false);
        }
    }

    @Override // k75.c
    public boolean onLoadMore() {
        this.f345706a.v(false, "rv-load-more", false);
        return true;
    }
}
