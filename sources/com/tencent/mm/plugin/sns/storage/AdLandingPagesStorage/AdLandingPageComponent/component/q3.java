package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class q3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r3 f155690d;

    public q3(r3 r3Var) {
        this.f155690d = r3Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DoNetSceneState$1");
        this.f155690d.f155715f.f155749r.q0(false);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DoNetSceneState$1");
    }
}
