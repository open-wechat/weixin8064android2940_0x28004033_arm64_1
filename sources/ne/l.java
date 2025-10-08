package ne;

import com.tencent.luggage.skyline.wxa.AppServiceSkylineExtensionImpl;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineRuntime;

/* loaded from: classes8.dex */
public final class l implements com.tencent.mm.plugin.appbrand.jsruntime.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f310607d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppServiceSkylineExtensionImpl f310608e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SkylineRuntime f310609f;

    public l(int i16, AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl, SkylineRuntime skylineRuntime) {
        this.f310607d = i16;
        this.f310608e = appServiceSkylineExtensionImpl;
        this.f310609f = skylineRuntime;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.x
    public final void onDestroy() {
        m2.j("AppServiceSkylineExtensionImpl", "v8 destroy callback " + this.f310607d + " mSkylineRuntimeJNIBootstrapDone:" + this.f310608e.f29224f, null);
        long runtimePtr = this.f310609f.getRuntimePtr();
        AppServiceSkylineExtensionImpl appServiceSkylineExtensionImpl = this.f310608e;
        AppServiceSkylineExtensionImpl.a(appServiceSkylineExtensionImpl, appServiceSkylineExtensionImpl.f29224f);
        synchronized (ke.d1.f288582a) {
            ke.b1 b1Var = (ke.b1) ke.d1.f288583b.get(Long.valueOf(runtimePtr));
            if (b1Var != null) {
                b1Var.f288568f.size();
            }
        }
        zc1.k0.b(new k(runtimePtr));
    }
}
