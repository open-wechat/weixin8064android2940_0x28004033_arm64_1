package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RangeWidget f158363d;

    public d8(RangeWidget rangeWidget) {
        this.f158363d = rangeWidget;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.RangeWidget$3");
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        int i16 = RangeWidget.f156858x;
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        jx3.v vVar = this.f158363d.f156869r;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        l0Var.Z(vVar.f284572d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.RangeWidget$3");
    }
}
