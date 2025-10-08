package ge;

import android.app.Activity;
import android.text.TextUtils;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.plugin.appbrand.ui.a8;
import com.tencent.mm.plugin.appbrand.widget.input.g1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f237656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigLU f237657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandStatObject f237658f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f237659g;

    public h(l lVar, n nVar, AppBrandInitConfigLU appBrandInitConfigLU, AppBrandStatObject appBrandStatObject) {
        this.f237659g = lVar;
        this.f237656d = nVar;
        this.f237657e = appBrandInitConfigLU;
        this.f237658f = appBrandStatObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar = this.f237659g;
        Activity activityR = lVar.r();
        LinkedList linkedList = g1.f86191u;
        g1 g1Var = (g1) activityR.findViewById(R.id.a0o);
        if (g1Var != null) {
            g1Var.c();
        }
        AppBrandInitConfigLU appBrandInitConfigLU = this.f237657e;
        n nVar = this.f237656d;
        if (nVar == null) {
            lVar.D(appBrandInitConfigLU.f72848d);
        }
        n nVar2 = (n) lVar.E(appBrandInitConfigLU.f72848d);
        appBrandInitConfigLU.R1 = this.f237658f;
        if (nVar2 == null) {
            appBrandInitConfigLU.f72860s = jc1.l.f(appBrandInitConfigLU.f72848d, "public:prepare", "\u5c0f\u7a0b\u5e8f\u73af\u5883\u521d\u59cb\u5316");
            jc1.l.e(appBrandInitConfigLU.f72848d, "internal:prepare", "createRuntime");
            nVar2 = (n) lVar.B(appBrandInitConfigLU);
            jc1.l.g(appBrandInitConfigLU.f72848d);
            if (nVar2 != null && nVar2.a0() != null) {
                k21.g gVar = ((k6) nVar2).f79178z2;
                if (!(gVar != null && gVar.f285773c.ordinal() <= 1)) {
                    boolean zB0 = nVar2.b0();
                    nb1.m mVar = nb1.m.PORTRAIT;
                    if (zB0) {
                        AppBrandInitConfigLU appBrandInitConfigLUA0 = nVar2.a0();
                        AppBrandUI appBrandUI = ((a8) lVar.f70516t).f84283a;
                        if (appBrandUI != null && !appBrandUI.isFinishing()) {
                            com.tencent.mm.plugin.appbrand.platform.window.activity.j orientationHandler = lVar.getOrientationHandler();
                            if (orientationHandler == null) {
                                m2.e("Luggage.AppBrandRuntimeContainerLU[AppBrandSplashAd]", "tryRequestOrientationWithSplashAd, appId:%s, orientation:%s, NULL orientationHandler", appBrandInitConfigLUA0.f72848d, appBrandInitConfigLUA0.f72852h);
                            } else {
                                String str = appBrandInitConfigLUA0.f72848d;
                                m2.j("Luggage.AppBrandRuntimeContainerLU[AppBrandSplashAd]", "tryRequestOrientationWithSplashAd, appId:%s, config.Orientation:%s", str, appBrandInitConfigLUA0.f72852h);
                                orientationHandler.b(mVar, new i(lVar, str));
                            }
                        }
                    } else {
                        AppBrandInitConfigLU appBrandInitConfigLUA02 = nVar2.a0();
                        if (!TextUtils.isEmpty(appBrandInitConfigLUA02.f72852h) && appBrandInitConfigLUA02.k()) {
                            com.tencent.mm.plugin.appbrand.platform.window.activity.j orientationHandler2 = lVar.getOrientationHandler();
                            if (orientationHandler2 == null) {
                                m2.e("Luggage.AppBrandRuntimeContainerLU[AppBrandSplashAd]", "tryRequestOrientationWithoutAd appId[%s] orientation[%s], NULL orientationHandler", appBrandInitConfigLUA02.f72848d, appBrandInitConfigLUA02.f72852h);
                            } else {
                                String str2 = appBrandInitConfigLUA02.f72848d;
                                m2.j("Luggage.AppBrandRuntimeContainerLU[AppBrandSplashAd]", "tryRequestOrientationWithoutAd, appId:%s, config.Orientation:%s", str2, appBrandInitConfigLUA02.f72852h);
                                nb1.m mVarC = nb1.m.c(appBrandInitConfigLUA02.f72852h);
                                if (mVarC != null) {
                                    mVar = mVarC;
                                }
                                orientationHandler2.b(mVar, new j(lVar, str2));
                            }
                        }
                    }
                }
            }
            jc1.l.e(appBrandInitConfigLU.f72848d, "internal:prepare", "loadNew");
            lVar.H(nVar, nVar2, appBrandInitConfigLU);
            jc1.l.g(appBrandInitConfigLU.f72848d);
        } else if (nVar == nVar2) {
            lVar.G(null, nVar2, appBrandInitConfigLU);
            lVar.I();
        } else {
            lVar.G(nVar, nVar2, appBrandInitConfigLU);
        }
        if (nVar2.s1() || !lVar.m(nVar2)) {
            return;
        }
        if (nVar2.f0() != null) {
            nVar2.k1(true);
        } else {
            nVar2.k1(false);
        }
    }
}
