package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class vb implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f160762d;

    public vb(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f160762d = snsAdNativeLandingPagesUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$26");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$26");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f160762d;
        String strO6 = SnsAdNativeLandingPagesUI.O6(snsAdNativeLandingPagesUI);
        SnsMethodCalculate.markStartTimeMs("access$6300", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        snsAdNativeLandingPagesUI.g7(strO6, (String) obj);
        SnsMethodCalculate.markEndTimeMs("access$6300", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$26");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$26");
        return f0Var;
    }
}
