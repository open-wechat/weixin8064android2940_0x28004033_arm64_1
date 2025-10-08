package pq3;

import com.tencent.mm.autogen.events.GetSnsTagListEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes7.dex */
public class k2 extends com.tencent.mm.sdk.event.n {
    public k2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsTagListListener");
        GetSnsTagListEvent getSnsTagListEvent = (GetSnsTagListEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsTagListListener");
        boolean z16 = false;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetSnsTagListListener", "GetSnsTagListEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsTagListListener");
        } else if (getSnsTagListEvent instanceof GetSnsTagListEvent) {
            z16 = true;
            if (getSnsTagListEvent.f51760g.f213834a == 0) {
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.d3(1));
            } else {
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.d3(getSnsTagListEvent.f51760g.f213834a));
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsTagListListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.GetSnsTagListListener", "mismatched event", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsTagListListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.GetSnsTagListListener");
        return z16;
    }
}
