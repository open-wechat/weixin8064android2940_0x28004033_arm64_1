package pw3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class p {

    /* renamed from: a */
    public static final p f331540a = new p();

    public static final void a(String str, String str2, int i16) {
        SnsMethodCalculate.markStartTimeMs("reportErrorInfo", "com.tencent.mm.plugin.sns.data.SnsAdErrorUtils");
        String str3 = "msg=" + str2;
        d0.b("ad_common_error_info_report", str, i16, 0, str3);
        m2.e("" + str, str3, null);
        if (i16 != -1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2023, i16);
        }
        SnsMethodCalculate.markEndTimeMs("reportErrorInfo", "com.tencent.mm.plugin.sns.data.SnsAdErrorUtils");
    }

    public static final void c(String str, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("throwOrReportErrorInfoToKv", "com.tencent.mm.plugin.sns.data.SnsAdErrorUtils");
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        m2.e("SnsAdErrorUtils", "throwOrReportErrorInfoToKv msg=" + str, null);
        m2.n("SnsAdErrorUtils", th6, "kv_error_msg:", new Object[0]);
        f331540a.b(str, th6);
        SnsMethodCalculate.markEndTimeMs("throwOrReportErrorInfoToKv", "com.tencent.mm.plugin.sns.data.SnsAdErrorUtils");
    }

    public static final void d(String str, SnsInfo snsInfo, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("throwOrReportErrorInfoToKvWithSnsInfo", "com.tencent.mm.plugin.sns.data.SnsAdErrorUtils");
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        p pVar = f331540a;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append("|aid=");
        sb6.append(snsInfo != null ? snsInfo.getAid() : null);
        sb6.append("|snsId=");
        sb6.append(snsInfo != null ? Long.valueOf(snsInfo.field_snsId) : null);
        pVar.b(sb6.toString(), th6);
        SnsMethodCalculate.markEndTimeMs("throwOrReportErrorInfoToKvWithSnsInfo", "com.tencent.mm.plugin.sns.data.SnsAdErrorUtils");
    }

    public final void b(String str, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("reportErrorInfoToKv", "com.tencent.mm.plugin.sns.data.SnsAdErrorUtils");
        StringBuilder sb6 = new StringBuilder("err=");
        sb6.append(th6 != null ? oh5.a.b(th6) : null);
        d0.b("ad_common_exception_report", str, 0, 0, wk5.p0.y0(wk5.i0.t(sb6.toString(), ",", ";", false, 4, null), 1500));
        SnsMethodCalculate.markEndTimeMs("reportErrorInfoToKv", "com.tencent.mm.plugin.sns.data.SnsAdErrorUtils");
    }
}
