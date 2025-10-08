package o51;

import com.tencent.mm.plugin.appbrand.jsapi.live.AppBrandLivePusherView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class j0 extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLivePusherView f316575d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f316576e;

    public j0(x0 x0Var, AppBrandLivePusherView appBrandLivePusherView, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        this.f316575d = appBrandLivePusherView;
        this.f316576e = tVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        com.tencent.mm.plugin.appbrand.x0.e(this.f316576e.getAppId(), this);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(com.tencent.mm.plugin.appbrand.w0 w0Var) {
        AppBrandLivePusherView appBrandLivePusherView = this.f316575d;
        appBrandLivePusherView.getClass();
        m2.j("MicroMsg.AppBrandLivePusherView", "onAppBrandPause pauseType:%s", w0Var);
        if (w0Var == com.tencent.mm.plugin.appbrand.w0.BACK || w0Var == com.tencent.mm.plugin.appbrand.w0.CLOSE || w0Var == com.tencent.mm.plugin.appbrand.w0.LAUNCH_MINI_PROGRAM) {
            ((q1) appBrandLivePusherView.f76739i).e(true);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        ((q1) this.f316575d.f76739i).j();
    }
}
