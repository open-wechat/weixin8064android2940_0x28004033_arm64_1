package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g3 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h3 f155470d;

    public g3(h3 h3Var) {
        this.f155470d = h3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$5$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$5$1$1");
        if (((Integer) obj).intValue() == 1) {
            i3 i3Var = this.f155470d.f155496d;
            u4 u4Var = i3Var.f155519d;
            if (u4Var.f155306d != null) {
                if (u4.j0(u4Var) == null) {
                    u4 u4Var2 = i3Var.f155519d;
                    Context context = u4Var2.f155306d;
                    com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, "", context.getString(R.string.j6s), false, true, null);
                    SnsMethodCalculate.markStartTimeMs("access$4702", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
                    u4Var2.f155802y = r3VarP;
                    SnsMethodCalculate.markEndTimeMs("access$4702", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
                }
                u4.j0(i3Var.f155519d).show();
            }
            u4.S(i3Var.f155519d).k(16);
            u4 u4Var3 = i3Var.f155519d;
            u4Var3.getClass();
            SnsMethodCalculate.markStartTimeMs("reportCancelDownloadTaskStart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 93);
            pw3.b0.f(u4Var3.P, u4Var3.L, 1, 12, u4Var3.M, u4Var3.N, 1, 1);
            SnsMethodCalculate.markStartTimeMs("setDownloadScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
            SnsMethodCalculate.markEndTimeMs("setDownloadScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
            SnsMethodCalculate.markStartTimeMs("reportCancelDownloadTaskStart", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            pw3.e eVar = new pw3.e();
            eVar.m(4001074);
            eVar.o(u4Var3.M);
            eVar.f(u4Var3.V);
            eVar.l(u4Var3.T);
            eVar.c(u4Var3.N);
            eVar.p(u4Var3.R);
            eVar.n(u4Var3.U);
            eVar.q(u4Var3.S);
            eVar.k(4);
            bv3.t0.a(eVar.a());
            SnsMethodCalculate.markEndTimeMs("reportCancelDownloadTaskStart", "com.tencent.mm.plugin.sns.ad.helper.AdConversionOnlineReportHelper");
            SnsMethodCalculate.markEndTimeMs("reportCancelDownloadTaskStart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$5$1$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$5$1$1");
        return f0Var;
    }
}
