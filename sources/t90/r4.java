package t90;

import com.tencent.mm.autogen.events.GetSnsResumeEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes6.dex */
public class r4 extends com.tencent.mm.sdk.event.n {
    public r4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.GetSnsResumeListener");
        GetSnsResumeEvent getSnsResumeEvent = (GetSnsResumeEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.GetSnsResumeListener");
        if (rg0.j1.a()) {
            getSnsResumeEvent.f51759g.f213765a = com.tencent.mm.plugin.sns.model.l4.cb().c();
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.GetSnsResumeListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetSnsResumeListener", "GetSnsResumeEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.GetSnsResumeListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.GetSnsResumeListener");
        return false;
    }
}
