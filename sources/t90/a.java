package t90;

import com.tencent.mm.autogen.events.ActiveStatusChangedForDataReportEvent;
import com.tencent.mm.plugin.sns.model.n7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes4.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.ActiveStatusChangedForDataReportListener");
        ActiveStatusChangedForDataReportEvent activeStatusChangedForDataReportEvent = (ActiveStatusChangedForDataReportEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.ActiveStatusChangedForDataReportListener");
        n7 n7VarDd = com.tencent.mm.plugin.sns.model.l4.dd();
        if ("SnsTimeLineUI".equals(activeStatusChangedForDataReportEvent.f51311g.f212666b)) {
            boolean z16 = activeStatusChangedForDataReportEvent.f51311g.f212665a;
            n7VarDd.f154766i = z16;
            if ((z16 && !zw3.a.a()) || n7VarDd.f154765h) {
                n7VarDd.v();
            }
            aw0.a2 a2VarMa = aw0.m2.ma();
            boolean z17 = n7VarDd.f154766i;
            a2VarMa.f9682f = z17;
            if (z17) {
                a2VarMa.g();
            }
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ActiveStatusChangedForDataReportListener");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.ActiveStatusChangedForDataReportListener");
        return false;
    }
}
