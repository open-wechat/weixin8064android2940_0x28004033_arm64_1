package dc4;

/* loaded from: classes13.dex */
public final class k0 implements tb4.c0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f210029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ui3.z f210030e;

    public k0(l0 l0Var, ui3.z zVar) {
        this.f210029d = l0Var;
        this.f210030e = zVar;
    }

    @Override // tb4.c0
    public void i(long j16, Object obj) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1468L, 0L);
        this.f210029d.f210032f.j(j16);
    }

    @Override // tb4.c0
    public void pause() {
        ui3.z.p(this.f210030e, ui3.y.f373233p1, null, 2, null);
    }

    @Override // tb4.c0
    public void resume() {
        ui3.z.p(this.f210030e, ui3.y.f373236q1, null, 2, null);
    }
}
