package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class nb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f160020d;

    public nb(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f160020d = snsAdNativeLandingPagesUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$20");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f160020d;
        com.tencent.mm.sdk.platformtools.m2.j(snsAdNativeLandingPagesUI.f156961e, "noCutOut, assistActivity, isHalfScreen=" + SnsAdNativeLandingPagesUI.V6(snsAdNativeLandingPagesUI), null);
        new com.tencent.mm.ui.t0(snsAdNativeLandingPagesUI, false, SnsAdNativeLandingPagesUI.S6(snsAdNativeLandingPagesUI), snsAdNativeLandingPagesUI.f156960d3);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$20");
    }
}
