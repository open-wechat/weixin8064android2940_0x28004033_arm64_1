package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class t3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w3 f155772d;

    public t3(w3 w3Var) {
        this.f155772d = w3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState$2");
        w3 w3Var = this.f155772d;
        u4.U(w3Var.f155863e.f155749r).setProgress(AdLandingPagesProxy.getInstance().getTaskProgress(u4.T(w3Var.f155863e.f155749r).f315118u1));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState$2");
    }
}
