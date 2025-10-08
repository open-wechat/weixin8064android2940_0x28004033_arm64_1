package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class u5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MaskLinearLayout f160686d;

    public u5(MaskLinearLayout maskLinearLayout) {
        this.f160686d = maskLinearLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout$1");
        MaskLinearLayout maskLinearLayout = this.f160686d;
        maskLinearLayout.setPressed(false);
        MaskLinearLayout.a(maskLinearLayout);
        maskLinearLayout.invalidate();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout$1");
    }
}
