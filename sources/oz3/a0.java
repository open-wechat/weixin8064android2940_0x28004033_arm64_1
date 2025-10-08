package oz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class a0 extends com.tencent.matrix.lifecycle.h {
    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        SnsMethodCalculate.markStartTimeMs("onEnterForeground", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil$1");
        SnsMethodCalculate.markStartTimeMs("access$getFeedID$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        String str = b0.f323501f;
        SnsMethodCalculate.markEndTimeMs("access$getFeedID$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        if (!x8.K0(str)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("access$getTotalBackgroundTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            long j16 = b0.f323504i;
            SnsMethodCalculate.markEndTimeMs("access$getTotalBackgroundTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            SnsMethodCalculate.markStartTimeMs("access$getEnterBackgroundTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            long j17 = b0.f323503h;
            SnsMethodCalculate.markEndTimeMs("access$getEnterBackgroundTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            SnsMethodCalculate.markStartTimeMs("access$setTotalBackgroundTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            b0.f323504i = j16 + (jCurrentTimeMillis - j17);
            SnsMethodCalculate.markEndTimeMs("access$setTotalBackgroundTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            StringBuilder sb6 = new StringBuilder("onEnterForeground backgrounTime:");
            SnsMethodCalculate.markStartTimeMs("access$getEnterBackgroundTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            long j18 = b0.f323503h;
            SnsMethodCalculate.markEndTimeMs("access$getEnterBackgroundTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            sb6.append(jCurrentTimeMillis - j18);
            sb6.append(", totalBackgroundTime:");
            SnsMethodCalculate.markStartTimeMs("access$getTotalBackgroundTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            long j19 = b0.f323504i;
            SnsMethodCalculate.markEndTimeMs("access$getTotalBackgroundTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            sb6.append(j19);
            m2.j("MicroMsg.SnsReportUtil", sb6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onEnterForeground", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil$1");
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        SnsMethodCalculate.markStartTimeMs("onExitForeground", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil$1");
        SnsMethodCalculate.markStartTimeMs("access$getFeedID$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        String str = b0.f323501f;
        SnsMethodCalculate.markEndTimeMs("access$getFeedID$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        if (!x8.K0(str)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("access$setEnterBackgroundTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            b0.f323503h = jCurrentTimeMillis;
            SnsMethodCalculate.markEndTimeMs("access$setEnterBackgroundTimeMs$p", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            m2.j("MicroMsg.SnsReportUtil", "onExitForeground current time:" + jCurrentTimeMillis, null);
        }
        SnsMethodCalculate.markEndTimeMs("onExitForeground", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil$1");
    }
}
