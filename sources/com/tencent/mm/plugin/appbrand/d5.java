package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import android.content.res.Resources;

/* loaded from: classes8.dex */
public class d5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandRuntime f73139d;

    /* renamed from: e */
    public final /* synthetic */ j5 f73140e;

    public d5(j5 j5Var, AppBrandRuntime appBrandRuntime) {
        this.f73140e = j5Var;
        this.f73139d = appBrandRuntime;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.AppBrandRuntimeContainerViewImpl", "removeImpl entered appId[%s]", this.f73139d.f70470m);
        b5 b5Var = new b5(this);
        if (!this.f73140e.m(this.f73139d)) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.AppBrandRuntimeContainerViewImpl", "removeImpl appId[%s], not in runtime stack, just cleanup", this.f73139d.f70470m);
            b5Var.run();
            return;
        }
        AppBrandRuntime appBrandRuntimeI = this.f73140e.i(this.f73139d);
        c5 c5Var = new c5(this, appBrandRuntimeI, b5Var);
        j5 j5Var = this.f73140e;
        AppBrandRuntime appBrandRuntime = this.f73139d;
        ge.m mVar = (ge.m) j5Var;
        mVar.getClass();
        Object[] objArr = new Object[2];
        objArr[0] = appBrandRuntimeI == null ? "null" : appBrandRuntimeI.f70470m;
        objArr[1] = appBrandRuntime.f70470m;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.AppBrandRuntimeContainerViewImplLu", "onRuntimeClose entered, in.appId[%s], out.appId[%s]", objArr);
        c5Var.run();
        if (mVar.getStackSize() > 1 || appBrandRuntimeI != null) {
            if (appBrandRuntime.m()) {
                ((com.tencent.mm.plugin.appbrand.ui.t8) ((com.tencent.mm.plugin.appbrand.ui.bd) uc.f.a(com.tencent.mm.plugin.appbrand.ui.bd.class))).l(appBrandRuntimeI, null, appBrandRuntime, null);
                return;
            }
            return;
        }
        Activity activity = mVar.getActivity();
        if (activity == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.AppBrandRuntimeContainerViewImplLu", "closeActivity: fail", null);
        } else if (!activity.isFinishing()) {
            activity.moveTaskToBack(true);
            if (mVar.getStackSize() <= 0) {
                activity.overridePendingTransition(0, 0);
            } else {
                ((com.tencent.mm.plugin.appbrand.ui.t8) ((com.tencent.mm.plugin.appbrand.ui.bd) uc.f.a(com.tencent.mm.plugin.appbrand.ui.bd.class))).j(activity, null);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.AppBrandRuntimeContainerViewImplLu", "onRuntimeClose: activity closed", null);
    }
}
