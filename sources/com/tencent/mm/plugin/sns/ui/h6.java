package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NewRangeWidget f158682d;

    public h6(NewRangeWidget newRangeWidget) {
        this.f158682d = newRangeWidget;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.NewRangeWidget$2");
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        String str = NewRangeWidget.f156651z;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        jx3.v vVar = this.f158682d.f156662r;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        l0Var.Z(vVar.f284572d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.NewRangeWidget$2");
    }
}
