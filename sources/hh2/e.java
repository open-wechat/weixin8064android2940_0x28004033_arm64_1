package hh2;

/* loaded from: classes9.dex */
public final class e implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f261644a;

    public e(z zVar) {
        this.f261644a = zVar;
    }

    @Override // k75.c
    public void a(boolean z16) {
        z zVar = this.f261644a;
        if (z16) {
            zVar.i(true, "rv-auto-refresh", true);
        } else {
            zVar.i(true, "rv-refresh", false);
        }
    }

    @Override // k75.c
    public boolean onLoadMore() {
        this.f261644a.i(false, "rv-load-more", false);
        return true;
    }
}
