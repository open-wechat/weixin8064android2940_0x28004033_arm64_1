package j1;

/* loaded from: classes12.dex */
public final class y1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f275883d;

    /* renamed from: e, reason: collision with root package name */
    public z1 f275884e;

    public y1(di5.l effect) {
        kotlin.jvm.internal.o.g(effect, "effect");
        this.f275883d = effect;
    }

    @Override // j1.d4
    public void a() {
        this.f275884e = (z1) this.f275883d.invoke(c2.f275571a);
    }

    @Override // j1.d4
    public void c() {
    }

    @Override // j1.d4
    public void d() {
        z1 z1Var = this.f275884e;
        if (z1Var != null) {
            z1Var.dispose();
        }
        this.f275884e = null;
    }
}
