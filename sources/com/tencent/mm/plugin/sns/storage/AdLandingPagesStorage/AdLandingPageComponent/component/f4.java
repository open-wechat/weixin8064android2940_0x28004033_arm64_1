package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.os.Message;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class f4 extends gt4.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f155447e;

    public f4(s4 s4Var) {
        this.f155447e = s4Var;
    }

    @Override // gt4.b, gt4.c
    public void a() {
        SnsMethodCalculate.markStartTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ReDownloadState");
        super.a();
        int i16 = u4.T(this.f155447e.f155749r).O1;
        ((rd5.t0) rd5.t0.f344539d).B(new e4(this));
        SnsMethodCalculate.markEndTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ReDownloadState");
    }

    @Override // gt4.c
    public boolean c(Message message) {
        SnsMethodCalculate.markStartTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ReDownloadState");
        int i16 = message.what;
        s4 s4Var = this.f155447e;
        int i17 = u4.T(s4Var.f155749r).O1;
        com.tencent.mm.sdk.platformtools.m2.j("LogStateTransitionState", hashCode() + "[ReDownloadState] recv msg.what " + message.what, null);
        if (message.what != 0) {
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ReDownloadState");
            return false;
        }
        u4.Y(s4Var.f155749r, 2);
        gt4.c cVar = s4Var.f155747p;
        SnsMethodCalculate.markStartTimeMs("access$7300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        s4Var.p(cVar);
        SnsMethodCalculate.markEndTimeMs("access$7300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 17);
        SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ReDownloadState");
        return true;
    }
}
