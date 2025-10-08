package o51;

import com.tencent.mm.plugin.appbrand.jsapi.live.AppBrandLivePusherView;

/* loaded from: classes8.dex */
public class k0 implements com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLivePusherView f316577d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f316578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.v0 f316579f;

    public k0(x0 x0Var, AppBrandLivePusherView appBrandLivePusherView, com.tencent.mm.plugin.appbrand.jsapi.t tVar, com.tencent.mm.plugin.appbrand.v0 v0Var) {
        this.f316577d = appBrandLivePusherView;
        this.f316578e = tVar;
        this.f316579f = v0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        this.f316577d.e();
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f316578e;
        tVar.n(this);
        com.tencent.mm.plugin.appbrand.x0.e(tVar.getAppId(), this.f316579f);
    }
}
