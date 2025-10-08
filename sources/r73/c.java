package r73;

/* loaded from: classes13.dex */
public final class c implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f342954d;

    public c(f fVar) {
        this.f342954d = fVar;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        this.f342954d.M(true);
    }

    @Override // ho4.f
    public void onResume() {
        boolean zH = js4.d.h();
        f fVar = this.f342954d;
        if (zH) {
            fVar.M(false);
        } else {
            fVar.M(js4.d.g());
        }
    }

    @Override // ho4.f
    public void onStop() {
    }
}
