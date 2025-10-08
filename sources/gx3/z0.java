package gx3;

import com.tencent.mm.autogen.events.ShareSnsReportStartEvent;
import com.tencent.mm.autogen.events.UpdateForwardMsgIdEvent;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.uz;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class z0 extends com.tencent.mm.sdk.event.n {
    public z0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        boolean zContains;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListener");
        UpdateForwardMsgIdEvent event = (UpdateForwardMsgIdEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListener");
        kotlin.jvm.internal.o.g(event, "event");
        uz uzVar = event.f52257g;
        if (uzVar != null && uzVar.f214305b == 1) {
            q qVar = q.f256896d;
            long j16 = uzVar.f214304a;
            qVar.getClass();
            SnsMethodCalculate.markStartTimeMs("updateMsgIdEventCallback", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
            synchronized (qVar.f233191c) {
                zContains = ((ArrayList) qVar.f233191c).contains(Long.valueOf(j16));
            }
            if (!zContains) {
                SnsMethodCalculate.markStartTimeMs("getSnsContentType", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
                SnsInfo snsInfoG1 = l4.ic().G1((int) j16);
                int i16 = snsInfoG1 != null ? snsInfoG1.field_type : -1;
                SnsMethodCalculate.markEndTimeMs("getSnsContentType", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
                m2.j("MicroMsg.ShareSnsReporter", "snsMsg insert  db, snsType = " + i16 + ' ', null);
                SnsMethodCalculate.markStartTimeMs("onShareStart", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
                ShareSnsReportStartEvent shareSnsReportStartEvent = new ShareSnsReportStartEvent();
                shareSnsReportStartEvent.f52117g.getClass();
                shareSnsReportStartEvent.e();
                shareSnsReportStartEvent.f52118h.getClass();
                SnsMethodCalculate.markEndTimeMs("onShareStart", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).sb("page_out", new p(j16));
            }
            SnsMethodCalculate.markEndTimeMs("updateMsgIdEventCallback", "com.tencent.mm.plugin.sns.report.ShareSnsReporter");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListener");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.report.UpdateSnsMsgIdListener");
        return false;
    }
}
