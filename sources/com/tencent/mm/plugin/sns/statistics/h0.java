package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes4.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f155096d;

    public h0(l0 l0Var) {
        this.f155096d = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$4");
        SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        l0 l0Var = this.f155096d;
        l0Var.f155124f0 = false;
        SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        String strV = j1.u().d().v(y2.USERINFO_SNS_EXPOSE_LAST_FEED_STRING, "");
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        l0Var.f155120d0 = strV;
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        int iR = j1.u().d().r(y2.USERINFO_FINDER_SYNC_EXPOSE_SNS_N_INT, 0);
        SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        l0Var.f155126g0 = iR;
        SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        String str = l0Var.f155120d0;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        int i16 = l0Var.f155126g0;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
        m2.j("MicroMsg.SnsReportHelper", "push enter sns timeline event lastExitSnsLastFeedId[%s] finderControllerNFeed[%d]", str, Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$4");
    }
}
