package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class p4 extends gt4.b {

    /* renamed from: e, reason: collision with root package name */
    public boolean f155669e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s4 f155670f;

    public p4(s4 s4Var) {
        this.f155670f = s4Var;
    }

    @Override // gt4.b, gt4.c
    public void a() {
        SnsMethodCalculate.markStartTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToInstallState");
        int i16 = u4.T(this.f155670f.f155749r).O1;
        super.a();
        if (AdLandingPagesProxy.getInstance().isApkExist(u4.T(this.f155670f.f155749r).f315118u1)) {
            ((rd5.t0) rd5.t0.f344539d).B(new o4(this));
            this.f155669e = true;
            SnsMethodCalculate.markEndTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToInstallState");
            return;
        }
        s4 s4Var = this.f155670f;
        gt4.c cVar = s4Var.f155742h;
        SnsMethodCalculate.markStartTimeMs("access$6400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        s4Var.p(cVar);
        SnsMethodCalculate.markEndTimeMs("access$6400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        SnsMethodCalculate.markEndTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToInstallState");
    }

    @Override // gt4.c
    public boolean c(Message message) {
        SnsMethodCalculate.markStartTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToInstallState");
        int i16 = message.what;
        s4 s4Var = this.f155670f;
        int i17 = u4.T(s4Var.f155749r).O1;
        com.tencent.mm.sdk.platformtools.m2.j("LogStateTransitionState", hashCode() + "[ToInstallState] recv msg.what " + message.what, null);
        int i18 = message.what;
        if (i18 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 16);
            AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.getInstance();
            u4 u4Var = s4Var.f155749r;
            if (adLandingPagesProxy.installApp(u4Var.f155306d, u4.T(u4Var).f315118u1, u4.T(s4Var.f155749r).A1, u4.T(s4Var.f155749r).f315117t1, u4.T(s4Var.f155749r).f315116s1, 1, u4.g0(s4Var.f155749r))) {
                this.f155669e = true;
                SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToInstallState");
                return true;
            }
            s4.r(s4Var, s4Var.f155749r.f155306d.getString(R.string.f48942j71));
            gt4.c cVar = s4Var.f155746o;
            SnsMethodCalculate.markStartTimeMs("access$6500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var.p(cVar);
            SnsMethodCalculate.markEndTimeMs("access$6500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToInstallState");
            return true;
        }
        if (i18 != 2) {
            if (i18 != 3) {
                SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToInstallState");
                return false;
            }
            if (this.f155669e) {
                this.f155669e = false;
            }
            gt4.c cVar2 = s4Var.f155745n;
            SnsMethodCalculate.markStartTimeMs("access$6800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var.p(cVar2);
            SnsMethodCalculate.markEndTimeMs("access$6800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToInstallState");
            return true;
        }
        if (AdLandingPagesProxy.getInstance().isPkgInstalled(u4.T(s4Var.f155749r).A1)) {
            if (this.f155669e) {
                this.f155669e = false;
            }
            gt4.c cVar3 = s4Var.f155745n;
            SnsMethodCalculate.markStartTimeMs("access$6600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var.p(cVar3);
            SnsMethodCalculate.markEndTimeMs("access$6600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        } else if (!AdLandingPagesProxy.getInstance().isApkExist(u4.T(s4Var.f155749r).f315118u1)) {
            gt4.c cVar4 = s4Var.f155742h;
            SnsMethodCalculate.markStartTimeMs("access$6700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var.p(cVar4);
            SnsMethodCalculate.markEndTimeMs("access$6700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        }
        SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToInstallState");
        return true;
    }
}
