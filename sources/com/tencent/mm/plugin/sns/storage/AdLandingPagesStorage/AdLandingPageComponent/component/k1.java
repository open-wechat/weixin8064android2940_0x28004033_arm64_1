package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class k1 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx3.v0 f155574d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f155575e;

    public k1(v0 v0Var, nx3.v0 v0Var2) {
        this.f155575e = v0Var;
        this.f155574d = v0Var2;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$6");
        Integer num = (Integer) obj;
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$6");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "rootViewHeight change with: height = [" + num + "]", null);
        if (num != null) {
            v0 v0Var = this.f155575e;
            if (v0.N(v0Var) != null) {
                ViewGroup.LayoutParams layoutParams = v0.N(v0Var).getLayoutParams();
                float fIntValue = num.intValue();
                nx3.v0 v0Var2 = this.f155574d;
                double d16 = v0Var2.G;
                nx3.a1 a1Var = v0Var2.H;
                layoutParams.height = (int) (fIntValue - mx3.z0.o(d16, a1Var.f315107a, a1Var.f315108b, a1Var.f315109c));
                v0.N(v0Var).setLayoutParams(layoutParams);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$6");
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$6");
    }
}
