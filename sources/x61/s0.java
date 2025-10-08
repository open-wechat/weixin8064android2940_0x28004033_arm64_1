package x61;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class s0 extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f420974d;

    /* renamed from: e */
    public final /* synthetic */ t0 f420975e;

    public s0(t0 t0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f420975e = t0Var;
        this.f420974d = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        m2.j("MicroMsg.JsApiSetKeepScreenOn", "onDestroy", null);
        t0 t0Var = this.f420975e;
        if (t0Var.D()) {
            t0Var.E();
        }
        com.tencent.mm.plugin.appbrand.x0.e(this.f420974d.getAppId(), this);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(com.tencent.mm.plugin.appbrand.w0 w0Var) {
        m2.j("MicroMsg.JsApiSetKeepScreenOn", "onPause", null);
        t0 t0Var = this.f420975e;
        if (t0Var.D()) {
            t0Var.E();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        m2.j("MicroMsg.JsApiSetKeepScreenOn", "onResume", null);
        t0 t0Var = this.f420975e;
        if (t0Var.f420982i) {
            t0Var.C();
        }
    }
}
