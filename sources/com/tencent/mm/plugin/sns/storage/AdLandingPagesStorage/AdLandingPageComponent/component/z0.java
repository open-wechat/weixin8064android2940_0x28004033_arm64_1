package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f156135d;

    public z0(v0 v0Var) {
        this.f156135d = v0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$13");
        v0 v0Var = this.f156135d;
        if (v0.T(v0Var) != null && v0.T(v0Var).isShowing()) {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "hideLoading", null);
            v0.T(v0Var).dismiss();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$13");
    }
}
