package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class s3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w3 f155740d;

    public s3(w3 w3Var) {
        this.f155740d = w3Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState$1");
        w3 w3Var = this.f155740d;
        u4.V(w3Var.f155863e.f155749r).setVisibility(8);
        u4.U(w3Var.f155863e.f155749r).setVisibility(0);
        w3Var.f155863e.f155749r.q0(true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState$1");
    }
}
