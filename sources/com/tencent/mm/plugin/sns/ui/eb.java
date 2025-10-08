package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class eb implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f158471a;

    public eb(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f158471a = snsAdNativeLandingPagesUI;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$12");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$12");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$12");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f158471a;
        com.tencent.mm.sdk.platformtools.m2.j(snsAdNativeLandingPagesUI.f156961e, "doAdNativeAntiAbuseScene end, errType = " + i16 + ", errNo = " + i17 + ", canvasAuthFailed = " + obj, null);
        if (i16 == 0 && i17 == 0 && obj != null) {
            try {
                wq4.k2 k2Var = new wq4.k2();
                k2Var.parseFrom((byte[]) obj);
                com.tencent.mm.sdk.platformtools.m2.e(snsAdNativeLandingPagesUI.f156961e, "checkNativeLandingPageAbuse, canvasAuthFailed=" + k2Var.f402823d, null);
                if (k2Var.f402823d != 0) {
                    SnsMethodCalculate.markStartTimeMs("access$3502", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    snsAdNativeLandingPagesUI.I2 = true;
                    SnsMethodCalculate.markEndTimeMs("access$3502", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                    com.tencent.mm.sdk.platformtools.x3.i(new db(this), 500L);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 113);
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e(snsAdNativeLandingPagesUI.f156961e, th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$12");
    }
}
