package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e0 f155087d;

    public d0(e0 e0Var) {
        this.f155087d = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$1$1");
        e0 e0Var = this.f155087d;
        l0 l0Var = e0Var.f155089e;
        Integer num = l0.f155110k0;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        LinkedHashMap linkedHashMap = l0Var.f155121e;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        l0 l0Var2 = e0Var.f155089e;
        LinkedHashMap linkedHashMap2 = e0Var.f155088d;
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        l0Var2.f155121e = linkedHashMap2;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        linkedHashMap.clear();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$1$1");
    }
}
