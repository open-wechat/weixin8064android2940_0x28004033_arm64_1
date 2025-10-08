package t90;

import com.tencent.mm.autogen.events.SnsLuckyMoneyIDKeyReportEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes6.dex */
public class w5 extends com.tencent.mm.sdk.event.n {
    public w5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListener");
        SnsLuckyMoneyIDKeyReportEvent snsLuckyMoneyIDKeyReportEvent = (SnsLuckyMoneyIDKeyReportEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListener");
        if (rg0.j1.a()) {
            if (snsLuckyMoneyIDKeyReportEvent instanceof SnsLuckyMoneyIDKeyReportEvent) {
                uw3.b.a(snsLuckyMoneyIDKeyReportEvent.f52164g.f212752a);
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsLuckyMoneyIDKeyReportListener", "SnsLuckyMoneyIDKeyReportEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsLuckyMoneyIDKeyReportListener");
        return false;
    }
}
