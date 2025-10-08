package vw3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import uw3.k;

/* loaded from: classes4.dex */
public abstract class a {
    public static void a(int i16, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.lucky.report.ReportReceiveQunZhong");
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.lucky.report.ReportReceiveQunZhong");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.lucky.report.ReportReceiveQunZhong");
        } else {
            String str = snsInfo.getTimeLine().Id;
            if (i16 == 2) {
                k.a(snsInfo);
            }
            ThreadLocal threadLocal = k.f376494a;
            SnsMethodCalculate.markStartTimeMs("getTotalMoney", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
            k.e(snsInfo, null);
            SnsMethodCalculate.markEndTimeMs("getTotalMoney", "com.tencent.mm.plugin.sns.lucky.model.SnsLuckyUtil");
            System.currentTimeMillis();
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.lucky.report.ReportReceiveQunZhong");
        }
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.lucky.report.ReportReceiveQunZhong");
    }
}
