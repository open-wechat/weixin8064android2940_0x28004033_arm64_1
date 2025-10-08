package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class wa implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ String f160903d;

    /* renamed from: e */
    public final /* synthetic */ SnsAdNativeLandingPagesPreviewUI f160904e;

    public wa(SnsAdNativeLandingPagesPreviewUI snsAdNativeLandingPagesPreviewUI, String str) {
        this.f160904e = snsAdNativeLandingPagesPreviewUI;
        this.f160903d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$4");
        String str = (String) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$4");
        if (str != null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdNativeLandingPagesPreviewUI", "jump use old xml " + str.length(), null);
            int i16 = SnsAdNativeLandingPagesPreviewUI.f156939i;
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            this.f160904e.M6(this.f160903d);
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$4");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$4");
        return f0Var;
    }
}
