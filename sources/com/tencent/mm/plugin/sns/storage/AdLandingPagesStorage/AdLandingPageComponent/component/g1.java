package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f155468d;

    public g1(v0 v0Var) {
        this.f155468d = v0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$2");
        v0 v0Var = this.f155468d;
        nx3.v0 v0Var2 = (nx3.v0) v0Var.w();
        StringBuilder sb6 = new StringBuilder("postDelayRunnable, cid is ");
        sb6.append(v0Var.x());
        sb6.append(", showLoadAnimation is ");
        sb6.append(v0Var2 != null ? Boolean.valueOf(v0Var2.f315235J) : "info is null");
        sb6.append(", mPageStartDisplay is ");
        sb6.append(v0.L(v0Var));
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", sb6.toString(), null);
        if (v0.N(v0Var) != null && v0Var2 != null && v0Var2.f315235J && !v0.L(v0Var)) {
            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
            v0Var.f155822x = true;
            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
            v0.N(v0Var).setAlpha(1.0f);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$2");
    }
}
