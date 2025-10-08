package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class xb implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f161637d;

    public xb(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f161637d = snsAdNativeLandingPagesUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$28");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$28");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f161637d;
        String strO6 = SnsAdNativeLandingPagesUI.O6(snsAdNativeLandingPagesUI);
        SnsMethodCalculate.markStartTimeMs("access$6600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        snsAdNativeLandingPagesUI.h7(strO6, (String) obj);
        SnsMethodCalculate.markEndTimeMs("access$6600", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$28");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$28");
        return f0Var;
    }
}
