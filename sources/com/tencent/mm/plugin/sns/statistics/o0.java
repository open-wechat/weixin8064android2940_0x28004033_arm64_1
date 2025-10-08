package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.autogen.mmdata.rpt.SnsUploadReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class o0 {

    /* renamed from: a */
    public static n0 f155222a = new n0();

    public static void a(int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("cdnCallback", "com.tencent.mm.plugin.sns.statistics.SnsUploadReportManager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = f155222a.f155156d.get(Integer.valueOf(i16)) == null ? 0L : ((Long) f155222a.f155156d.get(Integer.valueOf(i16))).longValue();
        if (jLongValue > 0) {
            f155222a.f155153a.f57841r = jCurrentTimeMillis - jLongValue;
        } else {
            f155222a.f155153a.f57841r = -1L;
        }
        n0 n0Var = f155222a;
        SnsUploadReportStruct snsUploadReportStruct = n0Var.f155153a;
        snsUploadReportStruct.f57833j = i16;
        snsUploadReportStruct.f57832i = 4L;
        snsUploadReportStruct.f57834k = i17;
        snsUploadReportStruct.f57835l = i18;
        b(n0Var);
        SnsMethodCalculate.markEndTimeMs("cdnCallback", "com.tencent.mm.plugin.sns.statistics.SnsUploadReportManager");
    }

    public static void b(n0 n0Var) {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.statistics.SnsUploadReportManager");
        n0Var.f155153a.k();
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.statistics.SnsUploadReportManager");
    }

    public static void c(int i16) {
        SnsMethodCalculate.markStartTimeMs("startUploadCDN", "com.tencent.mm.plugin.sns.statistics.SnsUploadReportManager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        f155222a.f155156d.put(Integer.valueOf(i16), Long.valueOf(jCurrentTimeMillis));
        n0 n0Var = f155222a;
        SnsUploadReportStruct snsUploadReportStruct = n0Var.f155153a;
        snsUploadReportStruct.f57840q = jCurrentTimeMillis - n0Var.f155155c;
        snsUploadReportStruct.f57833j = i16;
        snsUploadReportStruct.f57841r = 0L;
        snsUploadReportStruct.f57832i = 3L;
        b(n0Var);
        SnsMethodCalculate.markEndTimeMs("startUploadCDN", "com.tencent.mm.plugin.sns.statistics.SnsUploadReportManager");
    }
}
