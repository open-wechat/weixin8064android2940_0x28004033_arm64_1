package c81;

/* loaded from: classes6.dex */
public class s extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f20779d;

    public s(v vVar) {
        this.f20779d = vVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void d() {
        this.f20779d.f20795e.getWebView().m();
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(com.tencent.mm.plugin.appbrand.w0 w0Var) {
        if (w0Var == com.tencent.mm.plugin.appbrand.w0.LAUNCH_MINI_PROGRAM) {
            this.f20779d.f20795e.getWebView().m();
        }
    }
}
