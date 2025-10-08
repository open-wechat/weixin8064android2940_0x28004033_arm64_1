package t51;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.luggage.sdk.config.AppBrandInitWindowConfig;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import h21.e3;

/* loaded from: classes8.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandRuntime f361568d;

    public k(AppBrandRuntime appBrandRuntime) {
        this.f361568d = appBrandRuntime;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppBrandRuntime appBrandRuntime = this.f361568d;
        AppBrandInitConfigLU appBrandInitConfigLUA0 = ((ge.n) appBrandRuntime).a0();
        AppBrandInitWindowConfig appBrandInitWindowConfig = ((ge.n) appBrandRuntime).a0().f28803t1;
        if (appBrandInitWindowConfig == null) {
            appBrandInitWindowConfig = new AppBrandInitWindowConfig(false, 0, null, null, false, null, null, 127, null);
        }
        appBrandInitWindowConfig.f28824m = e3.DISABLED;
        appBrandInitConfigLUA0.f28803t1 = appBrandInitWindowConfig;
    }
}
