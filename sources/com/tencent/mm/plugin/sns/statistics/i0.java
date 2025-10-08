package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.HashSet;
import rg0.j1;

/* loaded from: classes4.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f155098d;

    public i0(l0 l0Var) {
        this.f155098d = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$5");
        l0 l0Var = this.f155098d;
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        HashSet hashSet = l0Var.f155130i0;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        synchronized (hashSet) {
            try {
                l0 l0Var2 = this.f155098d;
                SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                HashSet hashSet2 = l0Var2.f155130i0;
                SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                hashSet2.clear();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$5");
                throw th6;
            }
        }
        l0 l0Var3 = this.f155098d;
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        String str = l0Var3.f155122e0;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        l0Var3.f155120d0 = str;
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        l0 l0Var4 = this.f155098d;
        SnsMethodCalculate.markStartTimeMs("access$1002", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        l0Var4.f155128h0 = 0;
        SnsMethodCalculate.markEndTimeMs("access$1002", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_SNS_EXPOSE_LAST_FEED_STRING;
        l0 l0Var5 = this.f155098d;
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        String str2 = l0Var5.f155120d0;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        r2VarD.x(y2Var, str2);
        l0 l0Var6 = this.f155098d;
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        String str3 = l0Var6.f155120d0;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        l0 l0Var7 = this.f155098d;
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        String str4 = l0Var7.f155122e0;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        m2.j("MicroMsg.SnsReportHelper", "push exit sns timeline event lastExitSnsLastFeedId[%s] currExposeFeedId[%s]", str3, str4);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$5");
    }
}
