package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n4 f155497d;

    public h4(n4 n4Var) {
        this.f155497d = n4Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState$2");
        n4 n4Var = this.f155497d;
        u4.U(n4Var.f155639e.f155749r).setVisibility(8);
        if (!u4.W(n4Var.f155639e.f155749r)) {
            u4.V(n4Var.f155639e.f155749r).setVisibility(0);
        }
        u4.V(n4Var.f155639e.f155749r).setText(u4.T(n4Var.f155639e.f155749r).F);
        n4Var.f155639e.f155749r.q0(false);
        u4.U(n4Var.f155639e.f155749r).setProgress(0);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState$2");
    }
}
