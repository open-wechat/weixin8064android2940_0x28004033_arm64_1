package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d4 f155320d;

    public a4(d4 d4Var) {
        this.f155320d = d4Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState$1");
        d4 d4Var = this.f155320d;
        u4.U(d4Var.f155411e.f155749r).setVisibility(8);
        if (!u4.W(d4Var.f155411e.f155749r)) {
            u4.V(d4Var.f155411e.f155749r).setVisibility(0);
        }
        u4 u4Var = d4Var.f155411e.f155749r;
        SnsMethodCalculate.markStartTimeMs("access$5800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        boolean z16 = u4Var.X;
        SnsMethodCalculate.markEndTimeMs("access$5800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        if (z16) {
            u4.V(d4Var.f155411e.f155749r).setText(R.string.j6w);
        } else {
            u4.V(d4Var.f155411e.f155749r).setText(R.string.j6y);
        }
        d4Var.f155411e.f155749r.q0(true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState$1");
    }
}
