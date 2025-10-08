package pq3;

import com.tencent.mm.autogen.events.RemoveSnsTaskEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes4.dex */
public class y2 extends com.tencent.mm.sdk.event.n {
    public y2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListener");
        RemoveSnsTaskEvent removeSnsTaskEvent = (RemoveSnsTaskEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListener");
        boolean z16 = false;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemoveSnsTaskEventListener", "RemoveSnsTaskEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListener");
        } else if (removeSnsTaskEvent instanceof RemoveSnsTaskEvent) {
            if (removeSnsTaskEvent.f52025g.f214286a == 0) {
                com.tencent.mm.plugin.sns.model.t3.f154925e = true;
                com.tencent.mm.plugin.sns.model.t3 t3Var = new com.tencent.mm.plugin.sns.model.t3();
                SnsMethodCalculate.markStartTimeMs("cleanSnsTask", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
                t3Var.f154928b = System.currentTimeMillis();
                if (t3Var.f154927a) {
                    SnsMethodCalculate.markEndTimeMs("cleanSnsTask", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
                } else {
                    new com.tencent.mm.plugin.sns.model.s3(t3Var).f("");
                    SnsMethodCalculate.markEndTimeMs("cleanSnsTask", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
                }
            } else {
                com.tencent.mm.plugin.sns.model.t3.f154925e = false;
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListener");
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.RemoveSnsTaskEventListener", "mismatched event", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.RemoveSnsTaskEventListener");
        return z16;
    }
}
