package qb2;

/* loaded from: classes3.dex */
public final class fc implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final ho4.i0 f334367d;

    public fc(ho4.i0 i0Var) {
        this.f334367d = i0Var;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        nc.f334681a.E(pa.f334795d, "onPause scene: " + this.f334367d);
    }

    @Override // ho4.f
    public void onResume() {
        nc.f334681a.p("onResume scene: " + this.f334367d, false);
    }

    @Override // ho4.f
    public void onStop() {
        nc.f334681a.E(pa.f334796e, "onStop scene: " + this.f334367d);
        nc.f334701m = null;
    }
}
