package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class v3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f155830d;

    /* renamed from: e */
    public final /* synthetic */ w3 f155831e;

    public v3(w3 w3Var, int i16) {
        this.f155831e = w3Var;
        this.f155830d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState$4");
        int i16 = this.f155830d;
        if (i16 >= 0) {
            u4.U(this.f155831e.f155863e.f155749r).setProgress(i16);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState$4");
    }
}
