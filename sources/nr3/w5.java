package nr3;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.net.URLEncoder;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public abstract class w5 {
    public static void a(LinkedList linkedList) {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ad.helper.SnsAdLogItemReportHelper");
        if (linkedList.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdLogItemReportHelper", "report, logList.size=" + linkedList.size(), null);
            try {
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.j2(linkedList));
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdLogItemReportHelper", "report, exp=" + th6.toString(), null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdLogItemReportHelper", "report, logList.size=0", null);
        }
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ad.helper.SnsAdLogItemReportHelper");
    }

    public static void b(String str, int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("reportAdLiftLog", "com.tencent.mm.plugin.sns.ad.helper.SnsAdLogItemReportHelper");
        try {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1941, i16);
            LinkedList linkedList = new LinkedList();
            wq4.e3 e3Var = new wq4.e3();
            e3Var.f397871d = 13298;
            e3Var.f397873f = System.currentTimeMillis() / 1000;
            String strT0 = pw3.x0.t0(j16);
            e3Var.f397872e = new com.tencent.mm.protobuf.g(((TextUtils.isEmpty(str) ? "" : URLEncoder.encode(str, rv.f32703b)) + ",5," + i16 + "," + strT0).getBytes());
            linkedList.add(e3Var);
            a(linkedList);
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdLogItemReportHelper", "reportAdLiftLog() called with: uxinfo = [" + str + "], code = [" + i16 + "], snsId = [" + j16 + "]", null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdLogItemReportHelper", "reportAdLiftLog, error" + th6.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportAdLiftLog", "com.tencent.mm.plugin.sns.ad.helper.SnsAdLogItemReportHelper");
    }
}
