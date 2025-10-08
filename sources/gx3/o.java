package gx3;

import com.tencent.mm.autogen.events.ShareSnsReportEndEvent;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dl.iu;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public final class o implements fs4.a {
    @Override // fs4.a
    public void a(long j16, Map params) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("checkEnd", "com.tencent.mm.plugin.sns.report.ShareSnsReporter$updateMsgIdEventCallback$1$1$1");
        kotlin.jvm.internal.o.g(params, "params");
        q qVar = q.f256896d;
        SnsMethodCalculate.markStartTimeMs("access$onShareEnd", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
        qVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onShareEnd", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
        qVar.b(j16);
        ShareSnsReportEndEvent shareSnsReportEndEvent = new ShareSnsReportEndEvent();
        int i16 = (int) j16;
        iu iuVar = shareSnsReportEndEvent.f52116g;
        iuVar.f213190b = i16;
        SnsMethodCalculate.markStartTimeMs("getSnsContentType", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
        SnsInfo snsInfoG1 = l4.ic().G1(i16);
        int i17 = snsInfoG1 != null ? snsInfoG1.field_type : -1;
        SnsMethodCalculate.markEndTimeMs("getSnsContentType", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
        iuVar.f213189a = i17;
        iuVar.f213191c = params;
        SnsMethodCalculate.markStartTimeMs("isSendOk", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
        SnsInfo snsInfoG12 = l4.ic().G1(i16);
        if (snsInfoG12 != null) {
            z16 = !kotlin.jvm.internal.o.b(ah0.v.t(snsInfoG12.field_snsId), "0");
            SnsMethodCalculate.markEndTimeMs("isSendOk", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
        } else {
            SnsMethodCalculate.markEndTimeMs("isSendOk", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
            z16 = false;
        }
        iuVar.f213192d = z16;
        shareSnsReportEndEvent.e();
        SnsMethodCalculate.markEndTimeMs("onShareEnd", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
        SnsMethodCalculate.markEndTimeMs("access$onShareEnd", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
        synchronized (qVar.f233191c) {
            ((ArrayList) qVar.f233191c).remove(Long.valueOf(j16));
        }
        SnsMethodCalculate.markEndTimeMs("checkEnd", "com.tencent.mm.plugin.sns.report.ShareSnsReporter$updateMsgIdEventCallback$1$1$1");
    }
}
