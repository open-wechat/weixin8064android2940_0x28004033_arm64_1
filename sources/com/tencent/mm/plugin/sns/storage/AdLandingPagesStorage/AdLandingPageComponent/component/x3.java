package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class x3 extends gt4.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f156074e;

    public x3(s4 s4Var) {
        this.f156074e = s4Var;
    }

    @Override // gt4.b, gt4.c
    public void a() {
        SnsMethodCalculate.markStartTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$InitState");
        super.a();
        s4 s4Var = this.f156074e;
        int i16 = u4.T(s4Var.f155749r).O1;
        nx3.c cVarT = u4.T(s4Var.f155749r);
        cVarT.getClass();
        SnsMethodCalculate.markStartTimeMs("isSupportAndroid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdDownloadApkBtnInfo");
        int i17 = cVarT.C1;
        boolean z16 = i17 == 0 || i17 == 2;
        SnsMethodCalculate.markEndTimeMs("isSupportAndroid", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdDownloadApkBtnInfo");
        if (!z16) {
            gt4.c cVar = s4Var.f155748q;
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var.p(cVar);
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        } else if (AdLandingPagesProxy.getInstance().isApkExist(u4.T(s4Var.f155749r).f315118u1)) {
            gt4.c cVar2 = s4Var.f155744m;
            SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var.p(cVar2);
            SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        } else if (AdLandingPagesProxy.getInstance().isPkgInstalled(u4.T(s4Var.f155749r).A1)) {
            gt4.c cVar3 = s4Var.f155745n;
            SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var.p(cVar3);
            SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        } else {
            gt4.c cVar4 = s4Var.f155747p;
            SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var.p(cVar4);
            SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        }
        SnsMethodCalculate.markEndTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$InitState");
    }
}
