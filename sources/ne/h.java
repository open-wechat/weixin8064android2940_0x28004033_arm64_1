package ne;

import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.IBootstrapDoneCallback;

/* loaded from: classes8.dex */
public final class h implements IBootstrapDoneCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppServiceSkylineExtensionImpl f310581a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.service.x f310582b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f310583c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.f0 f310584d;

    public h(AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl, com.tencent.luggage.sdk.jsapi.component.service.x xVar, int i16, com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var) {
        this.f310581a = appServiceSkylineExtensionImpl;
        this.f310582b = xVar;
        this.f310583c = i16;
        this.f310584d = f0Var;
    }

    @Override // com.tencent.skyline.IBootstrapDoneCallback
    public void onDone() {
        AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl = this.f310581a;
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = this.f310582b;
        appServiceSkylineExtensionImpl.d(xVar, false);
        if (!appServiceSkylineExtensionImpl.f29230l) {
            appServiceSkylineExtensionImpl.e(new n(xVar));
            appServiceSkylineExtensionImpl.f29230l = true;
        }
        m2.j("AppServiceSkylineExtensionImpl", "SkylineGlobalReady " + this.f310583c, null);
        this.f310581a.f29224f = true;
        if (this.f310581a.f29225g) {
            this.f310584d.v0(new g(this.f310581a));
        }
    }
}
