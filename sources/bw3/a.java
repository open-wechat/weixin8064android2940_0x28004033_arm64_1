package bw3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.io.UnsupportedEncodingException;
import pw3.b0;

/* loaded from: classes4.dex */
public abstract class a {
    public static String a(String str, String str2, String str3, String str4) throws UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("appendShareReportParams", "com.tencent.mm.plugin.sns.adutils.AntiCheatingReportUtils");
        StringBuilder sb6 = new StringBuilder();
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String strA = b0.a(str3);
        sb6.append(strValueOf);
        sb6.append(",");
        sb6.append(str);
        sb6.append(",");
        sb6.append(str2);
        sb6.append(",");
        sb6.append(strA);
        sb6.append(",,,,");
        sb6.append(str4);
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("appendShareReportParams", "com.tencent.mm.plugin.sns.adutils.AntiCheatingReportUtils");
        return string;
    }

    public static void b(String str, String str2, String str3) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("doShareReport", "com.tencent.mm.plugin.sns.adutils.AntiCheatingReportUtils");
        try {
            SnsMethodCalculate.markStartTimeMs("shareTo", "com.tencent.mm.plugin.sns.adutils.AntiCheatingReportUtils");
            if (d3.E4(str)) {
                SnsMethodCalculate.markEndTimeMs("shareTo", "com.tencent.mm.plugin.sns.adutils.AntiCheatingReportUtils");
                i16 = 2;
            } else {
                SnsMethodCalculate.markEndTimeMs("shareTo", "com.tencent.mm.plugin.sns.adutils.AntiCheatingReportUtils");
                i16 = 1;
            }
            m2.j("AntiCheatingReportUtils", "shareType = " + i16, null);
            String strA = a(String.valueOf(i16), str, str2, str3);
            m2.j("AntiCheatingReportUtils", "reportScreenShotParams = " + strA, null);
            g0.INSTANCE.kvStat(19214, strA);
        } catch (Throwable th6) {
            m2.e("AntiCheatingReportUtils", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doShareReport", "com.tencent.mm.plugin.sns.adutils.AntiCheatingReportUtils");
    }
}
