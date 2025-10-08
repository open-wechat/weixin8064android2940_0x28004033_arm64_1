package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class r4 extends gt4.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f155716e;

    public r4(s4 s4Var) {
        this.f155716e = s4Var;
    }

    @Override // gt4.b, gt4.c
    public void a() {
        SnsMethodCalculate.markStartTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToOpenState");
        super.a();
        int i16 = u4.T(this.f155716e.f155749r).O1;
        if (AdLandingPagesProxy.getInstance().isPkgInstalled(u4.T(this.f155716e.f155749r).A1)) {
            ((rd5.t0) rd5.t0.f344539d).B(new q4(this));
        } else {
            s4 s4Var = this.f155716e;
            gt4.c cVar = s4Var.f155744m;
            SnsMethodCalculate.markStartTimeMs("access$6900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var.p(cVar);
            SnsMethodCalculate.markEndTimeMs("access$6900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        }
        SnsMethodCalculate.markEndTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToOpenState");
    }

    @Override // gt4.c
    public boolean c(Message message) {
        SnsMethodCalculate.markStartTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToOpenState");
        int i16 = message.what;
        s4 s4Var = this.f155716e;
        int i17 = u4.T(s4Var.f155749r).O1;
        com.tencent.mm.sdk.platformtools.m2.j("LogStateTransitionState", hashCode() + "[ToOpenState] recv msg.what " + message.what, null);
        int i18 = message.what;
        if (i18 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 12);
            mt3.o0 o0Var = new mt3.o0(u4.Z(s4Var.f155749r), u4.b0(s4Var.f155749r), u4.c0(s4Var.f155749r), 1, u4.d0(s4Var.f155749r), u4.e0(s4Var.f155749r), u4.f0(s4Var.f155749r), u4.g0(s4Var.f155749r), u4.h0(s4Var.f155749r));
            u4 u4Var = s4Var.f155749r;
            if (pw3.l0.f0(u4Var.f155306d, u4.T(u4Var).f315118u1, u4.T(s4Var.f155749r).A1, "", u4.T(s4Var.f155749r).N1, 2, o0Var)) {
                SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToOpenState");
                return true;
            }
            s4.r(s4Var, s4Var.f155749r.f155306d.getString(R.string.f48944j73));
            gt4.c cVar = s4Var.f155745n;
            SnsMethodCalculate.markStartTimeMs("access$7000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var.p(cVar);
            SnsMethodCalculate.markEndTimeMs("access$7000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToOpenState");
            return true;
        }
        if (i18 == 2) {
            if (!AdLandingPagesProxy.getInstance().isPkgInstalled(u4.T(s4Var.f155749r).A1)) {
                gt4.c cVar2 = s4Var.f155742h;
                SnsMethodCalculate.markStartTimeMs("access$7200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
                s4Var.p(cVar2);
                SnsMethodCalculate.markEndTimeMs("access$7200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            }
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToOpenState");
            return true;
        }
        if (i18 != 4) {
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToOpenState");
            return false;
        }
        gt4.c cVar3 = s4Var.f155742h;
        SnsMethodCalculate.markStartTimeMs("access$7100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        s4Var.p(cVar3);
        SnsMethodCalculate.markEndTimeMs("access$7100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToOpenState");
        return true;
    }
}
