package pq3;

import com.tencent.mm.autogen.events.SnsSyncEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class q4 extends com.tencent.mm.sdk.event.n {
    public q4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.SnsSyncListener");
        SnsSyncEvent snsSyncEvent = (SnsSyncEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.SnsSyncListener");
        boolean z16 = false;
        if (!(snsSyncEvent instanceof SnsSyncEvent)) {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.SnsSyncListener", "mismatched event", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.SnsSyncListener");
        } else if (rg0.j1.a()) {
            if (snsSyncEvent.f52182g.f214506a == 2) {
                String str = (String) rg0.j1.u().d().l(68377, null);
                int iR1 = ((com.tencent.mm.plugin.sns.storage.r1) cw3.q0.a()).r1();
                if (x8.K0(str) && iR1 == 0) {
                    z16 = true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSyncListener", "Strategy 3 isNotExistSnsNew %b", Boolean.valueOf(z16));
                if (z16) {
                    rg0.j1.i();
                    rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.c3(256));
                }
            } else {
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.c3(256));
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.SnsSyncListener");
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsSyncListener", "SnsSyncEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.SnsSyncListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.SnsSyncListener");
        return z16;
    }
}
