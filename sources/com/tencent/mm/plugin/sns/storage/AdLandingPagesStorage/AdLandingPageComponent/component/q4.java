package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class q4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r4 f155691d;

    public q4(r4 r4Var) {
        this.f155691d = r4Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToOpenState$1");
        r4 r4Var = this.f155691d;
        u4.U(r4Var.f155716e.f155749r).setVisibility(8);
        if (!u4.W(r4Var.f155716e.f155749r)) {
            u4.V(r4Var.f155716e.f155749r).setVisibility(0);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(u4.T(r4Var.f155716e.f155749r).T1)) {
            u4.V(r4Var.f155716e.f155749r).setText(R.string.j72);
        } else {
            u4.V(r4Var.f155716e.f155749r).setText(u4.T(r4Var.f155716e.f155749r).T1);
        }
        r4Var.f155716e.f155749r.q0(false);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToOpenState$1");
    }
}
