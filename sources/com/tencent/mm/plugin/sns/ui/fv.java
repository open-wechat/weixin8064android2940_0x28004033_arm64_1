package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class fv implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUserUI f158593d;

    public fv(SnsUserUI snsUserUI) {
        this.f158593d = snsUserUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUserUI$1");
        SnsUserUI snsUserUI = this.f158593d;
        if (SnsUserUI.K6(snsUserUI).M()) {
            SnsUserUI.K6(snsUserUI).O("");
        } else {
            SnsUserUI.K6(snsUserUI).K();
            SnsUserUI.K6(snsUserUI).O("");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUserUI$1");
    }
}
