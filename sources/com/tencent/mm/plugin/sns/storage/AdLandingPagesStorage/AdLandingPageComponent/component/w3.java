package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.os.Message;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class w3 extends gt4.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f155863e;

    public w3(s4 s4Var) {
        this.f155863e = s4Var;
    }

    @Override // gt4.b, gt4.c
    public void a() {
        SnsMethodCalculate.markStartTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState");
        super.a();
        int i16 = u4.T(this.f155863e.f155749r).O1;
        ((rd5.t0) rd5.t0.f344539d).B(new s3(this));
        j3 j3Var = new j3(u4.f0(this.f155863e.f155749r), u4.g0(this.f155863e.f155749r), u4.b0(this.f155863e.f155749r), u4.d0(this.f155863e.f155749r), u4.e0(this.f155863e.f155749r), u4.c0(this.f155863e.f155749r), u4.h0(this.f155863e.f155749r), u4.X(this.f155863e.f155749r), 4, 2);
        if (AdLandingPagesProxy.getInstance().isPaused(u4.T(this.f155863e.f155749r).f315118u1) || AdLandingPagesProxy.getInstance().isDownloading(u4.T(this.f155863e.f155749r).f315118u1)) {
            if (u4.k0(this.f155863e.f155749r) == null) {
                s4 s4Var = this.f155863e;
                u4.l0(s4Var.f155749r, new z3(s4Var, null));
            }
            ((rd5.t0) rd5.t0.f344539d).B(new t3(this));
            if (AdLandingPagesProxy.getInstance().resumeTask(u4.T(this.f155863e.f155749r).f315118u1, u4.T(this.f155863e.f155749r).A1, u4.T(this.f155863e.f155749r).B1, u4.k0(this.f155863e.f155749r), j3Var, 1)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 15);
            } else {
                AdLandingPagesProxy.getInstance().stopTask(u4.T(this.f155863e.f155749r).f315118u1, u4.k0(this.f155863e.f155749r));
                s4 s4Var2 = this.f155863e;
                gt4.c cVar = s4Var2.f155741g;
                SnsMethodCalculate.markStartTimeMs("access$5000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
                s4Var2.p(cVar);
                SnsMethodCalculate.markEndTimeMs("access$5000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            }
        } else {
            if (TextUtils.isEmpty(u4.T(this.f155863e.f155749r).f315116s1)) {
                s4 s4Var3 = this.f155863e;
                gt4.c cVar2 = s4Var3.f155747p;
                SnsMethodCalculate.markStartTimeMs("access$5100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
                s4Var3.p(cVar2);
                SnsMethodCalculate.markEndTimeMs("access$5100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
                SnsMethodCalculate.markEndTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState");
                return;
            }
            if (AdLandingPagesProxy.getInstance().isApkExist(u4.T(this.f155863e.f155749r).f315118u1)) {
                ((rd5.t0) rd5.t0.f344539d).B(new u3(this));
                s4 s4Var4 = this.f155863e;
                gt4.c cVar3 = s4Var4.f155744m;
                SnsMethodCalculate.markStartTimeMs("access$5200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
                s4Var4.p(cVar3);
                SnsMethodCalculate.markEndTimeMs("access$5200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
                SnsMethodCalculate.markEndTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState");
                return;
            }
            s4 s4Var5 = this.f155863e;
            u4.l0(s4Var5.f155749r, new z3(s4Var5, null));
            AdLandingPagesProxy.getInstance().stopTask(u4.T(this.f155863e.f155749r).f315118u1, u4.k0(this.f155863e.f155749r));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 13);
            AdLandingPagesProxy.getInstance().startDownload(u4.T(this.f155863e.f155749r).f315118u1, u4.T(this.f155863e.f155749r).f315119v1, u4.T(this.f155863e.f155749r).A1, u4.T(this.f155863e.f155749r).f315117t1, u4.T(this.f155863e.f155749r).f315116s1, u4.T(this.f155863e.f155749r).f315123z1, u4.T(this.f155863e.f155749r).B1, u4.k0(this.f155863e.f155749r), u4.T(this.f155863e.f155749r).f315122y1, j3Var, 1);
        }
        SnsMethodCalculate.markEndTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState");
    }

    @Override // gt4.c
    public boolean c(Message message) {
        SnsMethodCalculate.markStartTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState");
        if (message.what != 1) {
            int i16 = u4.T(this.f155863e.f155749r).O1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("LogStateTransitionState", hashCode() + "[DownloadingState] recv msg.what " + message.what, null);
        int i17 = message.what;
        if (i17 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 14);
            if (AdLandingPagesProxy.getInstance().pauseTask(u4.T(this.f155863e.f155749r).f315118u1) && AdLandingPagesProxy.getInstance().isPaused(u4.T(this.f155863e.f155749r).f315118u1)) {
                s4 s4Var = this.f155863e;
                gt4.c cVar = s4Var.f155743i;
                SnsMethodCalculate.markStartTimeMs("access$5300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
                s4Var.p(cVar);
                SnsMethodCalculate.markEndTimeMs("access$5300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            }
            this.f155863e.f155749r.r0();
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState");
            return true;
        }
        if (i17 == 1) {
            ((rd5.t0) rd5.t0.f344539d).B(new v3(this, message.arg1));
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState");
            return true;
        }
        if (i17 == 3) {
            s4 s4Var2 = this.f155863e;
            gt4.c cVar2 = s4Var2.f155745n;
            SnsMethodCalculate.markStartTimeMs("access$5400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var2.p(cVar2);
            SnsMethodCalculate.markEndTimeMs("access$5400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState");
            return true;
        }
        if (i17 == 7) {
            s4 s4Var3 = this.f155863e;
            gt4.c cVar3 = s4Var3.f155743i;
            SnsMethodCalculate.markStartTimeMs("access$5500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var3.p(cVar3);
            SnsMethodCalculate.markEndTimeMs("access$5500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState");
            return true;
        }
        if (i17 == 8) {
            s4 s4Var4 = this.f155863e;
            s4.r(s4Var4, s4Var4.f155749r.f155306d.getString(R.string.j6z));
            s4 s4Var5 = this.f155863e;
            gt4.c cVar4 = s4Var5.f155746o;
            SnsMethodCalculate.markStartTimeMs("access$5600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var5.p(cVar4);
            SnsMethodCalculate.markEndTimeMs("access$5600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState");
            return true;
        }
        if (i17 != 9) {
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState");
            return false;
        }
        u4 u4Var = this.f155863e.f155749r;
        u4Var.getClass();
        SnsMethodCalculate.markStartTimeMs("deferredDeepLink", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        AdLandingPagesProxy.getInstance().writeDeferredDeepLink(u4Var.o0().A1, u4Var.o0().N1);
        nr3.k.b(u4Var.o0().A1, u4Var.o0().N1);
        SnsMethodCalculate.markEndTimeMs("deferredDeepLink", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        s4 s4Var6 = this.f155863e;
        gt4.c cVar5 = s4Var6.f155744m;
        SnsMethodCalculate.markStartTimeMs("access$5700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        s4Var6.p(cVar5);
        SnsMethodCalculate.markEndTimeMs("access$5700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DownloadingState");
        return true;
    }
}
