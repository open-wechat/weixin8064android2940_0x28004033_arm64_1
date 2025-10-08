package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class va implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Intent f160760d;

    /* renamed from: e */
    public final /* synthetic */ SnsAdNativeLandingPagesPreviewUI f160761e;

    public va(SnsAdNativeLandingPagesPreviewUI snsAdNativeLandingPagesPreviewUI, Intent intent) {
        this.f160761e = snsAdNativeLandingPagesPreviewUI;
        this.f160760d = intent;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$3");
        String str = (String) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$3");
        if (str != null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdNativeLandingPagesPreviewUI", "jump use replaced xml " + str.length(), null);
            int i16 = SnsAdNativeLandingPagesPreviewUI.f156939i;
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            this.f160761e.L6(this.f160760d, str);
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$3");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$3");
        return f0Var;
    }
}
