package bi2;

/* loaded from: classes9.dex */
public final class m implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f16324a;

    public m(x xVar) {
        this.f16324a = xVar;
    }

    @Override // k75.c
    public void a(boolean z16) {
        x xVar = this.f16324a;
        if (z16) {
            xVar.e(true, "rv-auto-refresh", true);
        } else {
            xVar.e(true, "rv-refresh", false);
        }
    }

    @Override // k75.c
    public boolean onLoadMore() {
        this.f16324a.e(false, "rv-load-more", false);
        return true;
    }
}
