package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class n4 extends gt4.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f155639e;

    public n4(s4 s4Var) {
        this.f155639e = s4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0129  */
    @Override // gt4.b, gt4.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 445
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.n4.a():void");
    }

    @Override // gt4.c
    public boolean c(Message message) {
        SnsMethodCalculate.markStartTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState");
        int i16 = message.what;
        int i17 = u4.T(this.f155639e.f155749r).O1;
        com.tencent.mm.sdk.platformtools.m2.j("LogStateTransitionState", hashCode() + "[ToDownloadState]recv msg.what " + message.what, null);
        int i18 = message.what;
        if (i18 == 0) {
            if (AdLandingPagesProxy.getInstance().isDownloading(u4.T(this.f155639e.f155749r).f315118u1)) {
                s4 s4Var = this.f155639e;
                s4.r(s4Var, s4Var.f155749r.f155306d.getString(R.string.j6x));
            } else {
                ((rd5.t0) rd5.t0.f344539d).B(new m4(this));
            }
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState");
            return true;
        }
        if (i18 == 3) {
            s4 s4Var2 = this.f155639e;
            gt4.c cVar = s4Var2.f155745n;
            SnsMethodCalculate.markStartTimeMs("access$3800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var2.p(cVar);
            SnsMethodCalculate.markEndTimeMs("access$3800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState");
            return true;
        }
        if (i18 == 11) {
            s4 s4Var3 = this.f155639e;
            gt4.c cVar2 = s4Var3.f155742h;
            SnsMethodCalculate.markStartTimeMs("access$3900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var3.p(cVar2);
            SnsMethodCalculate.markEndTimeMs("access$3900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState");
            return true;
        }
        if (i18 != 12) {
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState");
            return false;
        }
        s4 s4Var4 = this.f155639e;
        gt4.c cVar3 = s4Var4.f155741g;
        SnsMethodCalculate.markStartTimeMs("access$4000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        s4Var4.p(cVar3);
        SnsMethodCalculate.markEndTimeMs("access$4000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState");
        return true;
    }
}
