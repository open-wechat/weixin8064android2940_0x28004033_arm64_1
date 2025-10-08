package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class i3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u4 f155519d;

    public i3(u4 u4Var) {
        this.f155519d = u4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$5");
        Context context = this.f155519d.f155306d;
        h3 h3Var = new h3(this);
        SnsMethodCalculate.markStartTimeMs("showRetentionDialog", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper");
        if (context instanceof Activity) {
            ts3.d dVar = new ts3.d(h3Var);
            SnsMethodCalculate.markStartTimeMs("showRetentionDialogInner", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper");
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
            i1Var.n(true);
            i1Var.e(true);
            i1Var.O1 = true;
            i1Var.f198461i = ts3.e.f366858d;
            i1Var.q(context.getString(R.string.j8g), 17, 0);
            i1Var.f198469q = new ts3.f(dVar);
            i1Var.u();
            SnsMethodCalculate.markEndTimeMs("showRetentionDialogInner", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper");
        }
        SnsMethodCalculate.markEndTimeMs("showRetentionDialog", "com.tencent.mm.plugin.sns.ad.landingpage.helper.download.DownloadDialogHelper");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$5");
    }
}
