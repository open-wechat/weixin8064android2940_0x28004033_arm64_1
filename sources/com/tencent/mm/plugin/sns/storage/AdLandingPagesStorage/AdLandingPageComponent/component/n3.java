package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class n3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f155637d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f155638e;

    public n3(s4 s4Var, String str) {
        this.f155638e = s4Var;
        this.f155637d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$2");
        tw4.e1.S(this.f155638e.f155749r.f155306d, this.f155637d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$2");
    }
}
