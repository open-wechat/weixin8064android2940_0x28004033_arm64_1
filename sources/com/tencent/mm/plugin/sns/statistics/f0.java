package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ px1.h f155091d;

    /* renamed from: e */
    public final /* synthetic */ g0 f155092e;

    public f0(g0 g0Var, px1.h hVar) {
        this.f155092e = g0Var;
        this.f155091d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size;
        int i16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$3$1");
        l0 l0Var = this.f155092e.f155093a;
        String str = this.f155091d.f331673a.f414667d;
        Integer num = l0.f155110k0;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        l0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("exposeSnsFeed", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        l0Var.f155122e0 = str;
        synchronized (l0Var.f155130i0) {
            try {
                l0Var.f155130i0.add(str);
                size = l0Var.f155130i0.size();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("exposeSnsFeed", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                throw th6;
            }
        }
        SnsMethodCalculate.markStartTimeMs("checkIsExposeLastSnsFeedEvent", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        if (!l0Var.f155124f0 && !x8.K0(l0Var.f155120d0) && x8.D0(l0Var.f155120d0, str)) {
            l0Var.J(3);
            l0Var.f155124f0 = true;
        }
        SnsMethodCalculate.markEndTimeMs("checkIsExposeLastSnsFeedEvent", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markStartTimeMs("checkIsPushExposeSnsFeedEvent", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        int i17 = l0Var.f155126g0;
        if (i17 > 0 && (i16 = size / i17) > l0Var.f155128h0) {
            l0Var.f155128h0 = i16;
            l0Var.J(4);
        }
        SnsMethodCalculate.markEndTimeMs("checkIsPushExposeSnsFeedEvent", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markEndTimeMs("exposeSnsFeed", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$3$1");
    }
}
