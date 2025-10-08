package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d4 extends gt4.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f155411e;

    public d4(s4 s4Var) {
        this.f155411e = s4Var;
    }

    @Override // gt4.b, gt4.c
    public void a() {
        SnsMethodCalculate.markStartTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState");
        super.a();
        int i16 = u4.T(this.f155411e.f155749r).O1;
        ((rd5.t0) rd5.t0.f344539d).B(new a4(this));
        if (u4.k0(this.f155411e.f155749r) == null) {
            s4 s4Var = this.f155411e;
            u4.l0(s4Var.f155749r, new z3(s4Var, null));
        }
        AdLandingPagesProxy.getInstance().addCallback(u4.T(this.f155411e.f155749r).f315118u1, u4.k0(this.f155411e.f155749r));
        SnsMethodCalculate.markEndTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState");
    }

    @Override // gt4.c
    public boolean c(Message message) {
        SnsMethodCalculate.markStartTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState");
        int i16 = message.what;
        int i17 = u4.T(this.f155411e.f155749r).O1;
        com.tencent.mm.sdk.platformtools.m2.j("LogStateTransitionState", hashCode() + "[PauseState] recv msg.what " + message.what, null);
        int i18 = message.what;
        if (i18 == 0) {
            if (AdLandingPagesProxy.getInstance().isDownloading(u4.T(this.f155411e.f155749r).f315118u1)) {
                s4 s4Var = this.f155411e;
                s4.r(s4Var, s4Var.f155749r.f155306d.getString(R.string.j6x));
            } else if (u4.i0(this.f155411e.f155749r)) {
                com.tencent.mm.sdk.platformtools.m2.j("LogStateTransitionState", "download not in wifi!", null);
                pw3.b0.e(u4.Z(this.f155411e.f155749r), u4.a0(this.f155411e.f155749r), 0, 14, u4.b0(this.f155411e.f155749r), u4.c0(this.f155411e.f155749r), 1);
                nr3.z.m(new pw3.c(u4.b0(this.f155411e.f155749r), u4.d0(this.f155411e.f155749r), u4.e0(this.f155411e.f155749r), u4.c0(this.f155411e.f155749r), u4.f0(this.f155411e.f155749r), u4.g0(this.f155411e.f155749r), u4.h0(this.f155411e.f155749r), u4.X(this.f155411e.f155749r), 102));
                tw4.e1.n(this.f155411e.f155749r.f155306d, R.string.l5x, R.string.l5y, new b4(this), null);
            } else {
                int i19 = u4.T(this.f155411e.f155749r).Q1;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageDownloadApkBtnComp.GroceryDownload", "showDownloadTip = " + i19, null);
                if (i19 == 1) {
                    s4.s(this.f155411e, 1);
                } else {
                    this.f155411e.k(12);
                }
            }
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState");
            return true;
        }
        if (i18 == 3) {
            s4 s4Var2 = this.f155411e;
            gt4.c cVar = s4Var2.f155745n;
            SnsMethodCalculate.markStartTimeMs("access$5900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var2.p(cVar);
            SnsMethodCalculate.markEndTimeMs("access$5900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState");
            return true;
        }
        if (i18 == 8) {
            s4 s4Var3 = this.f155411e;
            s4.r(s4Var3, s4Var3.f155749r.f155306d.getString(R.string.j6z));
            s4 s4Var4 = this.f155411e;
            gt4.c cVar2 = s4Var4.f155746o;
            SnsMethodCalculate.markStartTimeMs("access$6000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var4.p(cVar2);
            SnsMethodCalculate.markEndTimeMs("access$6000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState");
            return true;
        }
        switch (i18) {
            case 12:
                s4 s4Var5 = this.f155411e;
                gt4.c cVar3 = s4Var5.f155741g;
                SnsMethodCalculate.markStartTimeMs("access$6100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
                s4Var5.p(cVar3);
                SnsMethodCalculate.markEndTimeMs("access$6100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
                SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState");
                return true;
            case 13:
                s4 s4Var6 = this.f155411e;
                gt4.c cVar4 = s4Var6.f155741g;
                SnsMethodCalculate.markStartTimeMs("access$6200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
                s4Var6.p(cVar4);
                SnsMethodCalculate.markEndTimeMs("access$6200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
                SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState");
                return true;
            case 14:
                ((rd5.t0) rd5.t0.f344539d).B(new c4(this));
                s4 s4Var7 = this.f155411e;
                gt4.c cVar5 = s4Var7.f155742h;
                SnsMethodCalculate.markStartTimeMs("access$6300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
                s4Var7.p(cVar5);
                SnsMethodCalculate.markEndTimeMs("access$6300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
                SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState");
                return true;
            case 15:
                this.f155411e.f155749r.r0();
                SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState");
                return true;
            case 16:
                if (u4.k0(this.f155411e.f155749r) == null) {
                    s4 s4Var8 = this.f155411e;
                    u4.l0(s4Var8.f155749r, new z3(s4Var8, null));
                }
                AdLandingPagesProxy.getInstance().stopTask(u4.T(this.f155411e.f155749r).f315118u1, u4.k0(this.f155411e.f155749r));
                SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState");
                return true;
            default:
                SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$PauseState");
                return false;
        }
    }
}
