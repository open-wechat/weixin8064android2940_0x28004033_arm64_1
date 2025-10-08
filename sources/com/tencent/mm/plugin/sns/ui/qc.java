package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class qc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f160367d;

    public qc(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f160367d = snsAdNativeLandingPagesUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$8");
        com.tencent.mm.sdk.platformtools.m2.j(this.f160367d.f156961e, "after Connected", null);
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f160367d;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        ss3.f fVar = snsAdNativeLandingPagesUI.f157005u2;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        fVar.getClass();
        SnsMethodCalculate.markStartTimeMs("ipcEnd", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder");
        fVar.f358776f = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("ipcEnd", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder");
        if (this.f160367d.isFinishing() || this.f160367d.isDestroyed()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1673, 31);
        }
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI2 = this.f160367d;
        SnsMethodCalculate.markStartTimeMs("access$3200", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        snsAdNativeLandingPagesUI2.z7();
        SnsMethodCalculate.markEndTimeMs("access$3200", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        ((rd5.t0) rd5.t0.f344539d).p(new pc(this));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$8");
    }
}
