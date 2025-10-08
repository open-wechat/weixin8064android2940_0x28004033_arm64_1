package pw3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public abstract class d0 {
    public static void a(String str, String str2, int i16, int i17, String str3) {
        SnsMethodCalculate.markStartTimeMs("adTecReport", "com.tencent.mm.plugin.sns.data.SnsAdTecReportUtil");
        try {
        } catch (Throwable th6) {
            m2.e("SnsAdTecReportUtil", "adTecReport exp=" + th6.toString(), null);
        }
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("adTecReport", "com.tencent.mm.plugin.sns.data.SnsAdTecReportUtil");
            return;
        }
        boolean z16 = x8.f182599a;
        String str4 = str2 == null ? "" : str2;
        String str5 = str3 != null ? str3 : "";
        m2.j("SnsAdTecReportUtil", "adTecReport, actName=" + str + ", actValue=" + str4 + ", subType=" + i16 + ", subValue=" + i17 + ", extra=" + str5, null);
        if (str.equals("ad_common_exception_report")) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.E(19789, str, str4, Integer.valueOf(i16), Integer.valueOf(i17), str5);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19789, str, str4, Integer.valueOf(i16), Integer.valueOf(i17), str5);
        }
        SnsMethodCalculate.markEndTimeMs("adTecReport", "com.tencent.mm.plugin.sns.data.SnsAdTecReportUtil");
    }

    public static void b(String str, String str2, int i16, int i17, String str3) {
        SnsMethodCalculate.markStartTimeMs("adTecReportOnSubThread", "com.tencent.mm.plugin.sns.data.SnsAdTecReportUtil");
        ((rd5.t0) rd5.t0.f344539d).p(new c0(str, str2, i16, i17, str3));
        SnsMethodCalculate.markEndTimeMs("adTecReportOnSubThread", "com.tencent.mm.plugin.sns.data.SnsAdTecReportUtil");
    }
}
