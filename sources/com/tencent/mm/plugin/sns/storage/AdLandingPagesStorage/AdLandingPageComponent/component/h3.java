package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h3 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i3 f155496d;

    public h3(i3 i3Var) {
        this.f155496d = i3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$5$1");
        Integer num = (Integer) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$5$1");
        int iIntValue = num.intValue();
        i3 i3Var = this.f155496d;
        if (iIntValue == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 91);
            u4.S(i3Var.f155519d).k(0);
            u4 u4Var = i3Var.f155519d;
            pw3.b0.f(u4.Z(u4Var), u4.a0(u4Var), 4, 11, u4.b0(u4Var), u4.c0(u4Var), 1, 1);
        } else if (num.intValue() == 3) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1958, 92);
            String strZ = u4.Z(i3Var.f155519d);
            u4 u4Var2 = i3Var.f155519d;
            pw3.b0.f(strZ, u4.a0(u4Var2), 5, 11, u4.b0(u4Var2), u4.c0(u4Var2), 1, 1);
            pw3.b0.f(u4.Z(u4Var2), u4.a0(u4Var2), 0, 12, u4.b0(u4Var2), u4.c0(u4Var2), 1, 1);
            Context context = u4Var2.f155306d;
            g3 g3Var = new g3(this);
            SnsMethodCalculate.markStartTimeMs("showDeletionConfirmDialog", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper");
            if (context instanceof Activity) {
                ts3.a aVar = new ts3.a(g3Var);
                SnsMethodCalculate.markStartTimeMs("showDeletionDialogInner", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper");
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
                i1Var.n(true);
                i1Var.O1 = true;
                i1Var.f198461i = ts3.b.f366855d;
                i1Var.q(context.getString(R.string.j6v), 17, 0);
                i1Var.f198469q = new ts3.c(aVar);
                i1Var.u();
                SnsMethodCalculate.markEndTimeMs("showDeletionDialogInner", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper");
            }
            SnsMethodCalculate.markEndTimeMs("showDeletionConfirmDialog", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$5$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$5$1");
        return f0Var;
    }
}
