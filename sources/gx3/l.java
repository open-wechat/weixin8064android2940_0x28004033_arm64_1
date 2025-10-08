package gx3;

import com.tencent.mm.autogen.events.ShareSnsReportEndEvent;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.iu;
import java.util.LinkedHashMap;
import java.util.Map;
import vr.y1;

/* loaded from: classes7.dex */
public final class l extends com.tencent.mm.sdk.event.n {
    public l() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.report.ShareSnsEndListener");
        ShareSnsReportEndEvent event = (ShareSnsReportEndEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.report.ShareSnsEndListener");
        kotlin.jvm.internal.o.g(event, "event");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        iu iuVar = event.f52116g;
        if (iuVar != null) {
            if (iuVar.f213191c != null) {
                y1 y1Var = (y1) bv4.n0.c(y1.class);
                Map sdkParams = iuVar.f213191c;
                kotlin.jvm.internal.o.f(sdkParams, "sdkParams");
                a15.a0 a0Var = (a15.a0) y1Var;
                a0Var.getClass();
                linkedHashMap.putAll(a0Var.aa(sdkParams));
            }
            SnsInfo snsInfoG1 = l4.ic().G1(iuVar.f213190b);
            if (snsInfoG1 != null) {
                linkedHashMap.put("sns_feed_id", ah0.v.t(snsInfoG1.field_snsId));
                linkedHashMap.put("sns_feed_local_id", snsInfoG1.getLocalid());
            }
            linkedHashMap.put("sns_content_type", Integer.valueOf(iuVar.f213189a));
            linkedHashMap.put("forward_result", Integer.valueOf(iuVar.f213192d ? 1 : 0));
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("sdk_forward_sns", linkedHashMap, 30644);
        m2.j("MicroMsg.reportShareSns", "report 30644 " + linkedHashMap, null);
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.report.ShareSnsEndListener");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.report.ShareSnsEndListener");
        return false;
    }
}
