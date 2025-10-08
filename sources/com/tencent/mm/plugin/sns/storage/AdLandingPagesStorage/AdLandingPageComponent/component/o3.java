package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.Button;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class o3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p3 f155651d;

    public o3(p3 p3Var) {
        this.f155651d = p3Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DisableUnsupportPlatformState$1");
        p3 p3Var = this.f155651d;
        u4.U(p3Var.f155668e.f155749r).setVisibility(8);
        s4 s4Var = p3Var.f155668e;
        u4.V(s4Var.f155749r).setEnabled(false);
        u4.V(s4Var.f155749r).setText(!TextUtils.isEmpty(u4.T(s4Var.f155749r).D1) ? u4.T(s4Var.f155749r).D1 : "\u6682\u4e0d\u652f\u6301\u5b89\u5353\u624b\u673a");
        if (!u4.W(s4Var.f155749r)) {
            u4.V(s4Var.f155749r).setVisibility(0);
        }
        u4 u4Var = s4Var.f155749r;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        Button button = u4Var.f155800x;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        button.setEnabled(false);
        s4Var.f155749r.q0(false);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DisableUnsupportPlatformState$1");
    }
}
