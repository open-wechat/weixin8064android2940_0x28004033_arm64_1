package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.ze3;

/* loaded from: classes4.dex */
public class v2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ze3 f155828d;

    /* renamed from: e */
    public final /* synthetic */ w2 f155829e;

    public v2(w2 w2Var, ze3 ze3Var) {
        this.f155829e = w2Var;
        this.f155828d = ze3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent$6$2");
        w2 w2Var = this.f155829e;
        z2 z2Var = w2Var.f155862b;
        nx3.r rVar = w2Var.f155861a;
        String str = this.f155828d.f415958d;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        z2Var.T(rVar, str);
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent$6$2");
    }
}
