package c81;

/* loaded from: classes6.dex */
public final class o1 implements com.tencent.mm.plugin.appbrand.jsapi.x, com.tencent.mm.plugin.appbrand.jsapi.v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f20747d;

    public o1(r1 r1Var) {
        this.f20747d = r1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.x
    public void b() {
        r1 r1Var = this.f20747d;
        r1Var.f20771s.onResume();
        v0 v0Var = (v0) r1Var.getController();
        v0Var.g0().X(true);
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = v0Var.S1;
        if (oVar != null) {
            oVar.post(new i0(v0Var));
        } else {
            kotlin.jvm.internal.o.o("mView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public void c() {
        r1 r1Var = this.f20747d;
        r1Var.f20771s.onPause();
        ((v0) r1Var.getController()).g0().X(false);
    }
}
