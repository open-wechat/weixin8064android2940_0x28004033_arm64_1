package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l1 f157968d;

    public a1(l1 l1Var) {
        this.f157968d = l1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$10");
        l1 l1Var = this.f157968d;
        l1Var.f159697l.clearFocus();
        l1Var.f159697l.requestFocus();
        l1Var.f159697l.setToSendTextColor(true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$10");
    }
}
