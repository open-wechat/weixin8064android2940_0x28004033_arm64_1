package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class xu implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUserUI f161697d;

    public xu(SnsUserUI snsUserUI) {
        this.f161697d = snsUserUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUserUI$12");
        int i16 = SnsUserUI.U;
        SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsUserUI snsUserUI = this.f161697d;
        boolean z16 = snsUserUI.f157881s;
        SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsUserUI", "too fast that it finish", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUserUI$12");
            return;
        }
        com.tencent.mm.plugin.sns.model.d6 d6VarR6 = SnsUserUI.R6(snsUserUI);
        ((lv) SnsUserUI.M6(snsUserUI)).getType();
        d6VarR6.w(2, SnsUserUI.L6(snsUserUI), snsUserUI);
        ((lv) SnsUserUI.M6(snsUserUI)).getType();
        ((lv) SnsUserUI.M6(snsUserUI)).getClass();
        SnsMethodCalculate.markStartTimeMs("isToResume", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        SnsMethodCalculate.markEndTimeMs("isToResume", "com.tencent.mm.plugin.sns.ui.SnsUserUI$4");
        com.tencent.mm.plugin.sns.model.d6 d6VarR62 = SnsUserUI.R6(snsUserUI);
        ((lv) SnsUserUI.M6(snsUserUI)).getType();
        String strL6 = SnsUserUI.L6(snsUserUI);
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        boolean z17 = snsUserUI.f157876n;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        d6VarR62.e(2, strL6, z17, SnsUserUI.O6(snsUserUI), SnsUserUI.Q6(snsUserUI));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUserUI$12");
    }
}
