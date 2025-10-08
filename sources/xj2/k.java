package xj2;

/* loaded from: classes3.dex */
public final class k implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f424157d;

    public k(l lVar) {
        this.f424157d = lVar;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        this.f424157d.b("onPause");
    }

    @Override // ho4.f
    public void onResume() {
        this.f424157d.a("onResume");
    }

    @Override // ho4.f
    public void onStop() {
        l lVar = this.f424157d;
        lVar.b("onStop");
        lVar.f424180a = null;
    }
}
