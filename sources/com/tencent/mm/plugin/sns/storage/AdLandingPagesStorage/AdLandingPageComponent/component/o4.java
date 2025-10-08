package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class o4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p4 f155652d;

    public o4(p4 p4Var) {
        this.f155652d = p4Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToInstallState$1");
        p4 p4Var = this.f155652d;
        u4.U(p4Var.f155670f.f155749r).setVisibility(8);
        s4 s4Var = p4Var.f155670f;
        if (!u4.W(s4Var.f155749r)) {
            u4.V(s4Var.f155749r).setVisibility(0);
        }
        u4 u4Var = s4Var.f155749r;
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        boolean z16 = u4Var.Y;
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        if (z16) {
            u4.V(s4Var.f155749r).setText(u4.T(s4Var.f155749r).T1);
        } else {
            u4.V(s4Var.f155749r).setText(R.string.j70);
        }
        s4Var.f155749r.q0(false);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToInstallState$1");
    }
}
