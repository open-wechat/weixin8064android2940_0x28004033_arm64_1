package ne;

/* loaded from: classes8.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.service.x f310618d;

    public n(com.tencent.luggage.sdk.jsapi.component.service.x xVar) {
        this.f310618d = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean z16 = ke.h.f288617h;
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = this.f310618d;
        if (!z16) {
            xVar.i0("onSkylineGlobalReady", "", xVar.hashCode(), 0);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = xVar.getF139120e();
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var = f139120e != null ? (com.tencent.mm.plugin.appbrand.jsruntime.f0) f139120e.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class) : null;
        if (f0Var != null) {
            f0Var.post(new m(xVar));
        }
    }
}
