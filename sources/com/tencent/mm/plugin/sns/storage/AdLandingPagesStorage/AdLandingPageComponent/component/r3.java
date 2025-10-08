package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class r3 extends gt4.b {

    /* renamed from: e, reason: collision with root package name */
    public long f155714e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s4 f155715f;

    public r3(s4 s4Var) {
        this.f155715f = s4Var;
    }

    @Override // gt4.b, gt4.c
    public void a() {
        SnsMethodCalculate.markStartTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DoNetSceneState");
        super.a();
        int i16 = u4.T(this.f155715f.f155749r).O1;
        this.f155714e = System.currentTimeMillis();
        String strB0 = u4.b0(this.f155715f.f155749r);
        String strD0 = u4.d0(this.f155715f.f155749r);
        int iE0 = u4.e0(this.f155715f.f155749r);
        String strC0 = u4.c0(this.f155715f.f155749r);
        String strF0 = u4.f0(this.f155715f.f155749r);
        String strG0 = u4.g0(this.f155715f.f155749r);
        String strH0 = u4.h0(this.f155715f.f155749r);
        ArrayList arrayList = nr3.z.f313933a;
        SnsMethodCalculate.markStartTimeMs("reportDoNetSceneBeforeDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4001021);
            eVar.o(strB0);
            eVar.f(strD0);
            eVar.l(iE0);
            eVar.c(strC0);
            eVar.p(strF0);
            eVar.n(strG0);
            eVar.q(strH0);
            eVar.k(4);
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportDoNetSceneBeforeDownload, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportDoNetSceneBeforeDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.getInstance();
        String str = u4.T(this.f155715f.f155749r).f315118u1;
        String str2 = u4.T(this.f155715f.f155749r).A1;
        String str3 = u4.T(this.f155715f.f155749r).f315120w1;
        u4 u4Var = this.f155715f.f155749r;
        adLandingPagesProxy.doAdChannelScene(str, str2, str3, u4Var.f155801x0, u4.T(u4Var).f315122y1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 24);
        com.tencent.mm.sdk.platformtools.m2.j("LogStateTransitionState", "[DoNetSceneState], appid=" + u4.T(this.f155715f.f155749r).f315118u1 + ", pkg=" + u4.T(this.f155715f.f155749r).A1 + ", channelId=" + u4.T(this.f155715f.f155749r).f315120w1 + ", useGameDownloadWidget=" + u4.T(this.f155715f.f155749r).f315122y1 + ", hash=" + hashCode(), null);
        ((rd5.t0) rd5.t0.f344539d).B(new q3(this));
        SnsMethodCalculate.markEndTimeMs("enter", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DoNetSceneState");
    }

    @Override // gt4.c
    public boolean c(Message message) {
        SnsMethodCalculate.markStartTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DoNetSceneState");
        int i16 = message.what;
        s4 s4Var = this.f155715f;
        int i17 = u4.T(s4Var.f155749r).O1;
        com.tencent.mm.sdk.platformtools.m2.j("LogStateTransitionState", hashCode() + "[DoNetSceneState]recv msg.what " + message.what, null);
        if (AdLandingPagesProxy.getInstance().isApkExist(u4.T(s4Var.f155749r).f315118u1)) {
            gt4.c cVar = s4Var.f155744m;
            SnsMethodCalculate.markStartTimeMs("access$4300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var.p(cVar);
            SnsMethodCalculate.markEndTimeMs("access$4300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DoNetSceneState");
            return true;
        }
        int i18 = message.what;
        if (i18 == 5) {
            s4.r(s4Var, s4Var.f155749r.f155306d.getString(R.string.j6z));
            gt4.c cVar2 = s4Var.f155746o;
            SnsMethodCalculate.markStartTimeMs("access$4500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var.p(cVar2);
            SnsMethodCalculate.markEndTimeMs("access$4500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DoNetSceneState");
            return true;
        }
        if (i18 != 6) {
            if (i18 != 10) {
                SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DoNetSceneState");
                return false;
            }
            gt4.c cVar3 = s4Var.f155742h;
            SnsMethodCalculate.markStartTimeMs("access$4600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            s4Var.p(cVar3);
            SnsMethodCalculate.markEndTimeMs("access$4600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
            SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DoNetSceneState");
            return true;
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.f155714e);
        gt4.c cVar4 = s4Var.f155742h;
        SnsMethodCalculate.markStartTimeMs("access$4400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        s4Var.p(cVar4);
        SnsMethodCalculate.markEndTimeMs("access$4400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        String strB0 = u4.b0(s4Var.f155749r);
        String strD0 = u4.d0(s4Var.f155749r);
        int iE0 = u4.e0(s4Var.f155749r);
        String strC0 = u4.c0(s4Var.f155749r);
        String strF0 = u4.f0(s4Var.f155749r);
        String strG0 = u4.g0(s4Var.f155749r);
        String strH0 = u4.h0(s4Var.f155749r);
        SnsMethodCalculate.markStartTimeMs("setCostTime", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
        SnsMethodCalculate.markEndTimeMs("setCostTime", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
        ArrayList arrayList = nr3.z.f313933a;
        SnsMethodCalculate.markStartTimeMs("reportDoNetSceneSuccBeforeDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        try {
            pw3.e eVar = new pw3.e();
            eVar.m(4001022);
            eVar.o(strB0);
            eVar.f(strD0);
            eVar.l(iE0);
            eVar.c(strC0);
            eVar.p(strF0);
            eVar.n(strG0);
            eVar.q(strH0);
            eVar.k(4);
            eVar.g(iCurrentTimeMillis);
            bv3.t0.a(eVar.a());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdConversionOnlineReportHelper", "reportDoNetSceneSuccBeforeDownload, exp is " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportDoNetSceneSuccBeforeDownload", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
        this.f155714e = 0L;
        SnsMethodCalculate.markEndTimeMs("processMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$DoNetSceneState");
        return true;
    }
}
