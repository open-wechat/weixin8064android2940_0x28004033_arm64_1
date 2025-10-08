package pq3;

import com.tencent.mm.autogen.events.SnsfillEventInfoEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import dl.gx;
import dl.hx;

/* loaded from: classes4.dex */
public class s4 extends com.tencent.mm.sdk.event.n {
    public s4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.SnsfillEventInfoListener");
        SnsfillEventInfoEvent snsfillEventInfoEvent = (SnsfillEventInfoEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.SnsfillEventInfoListener");
        boolean z16 = false;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsfillEventInfoListener", "SnsfillEventInfoEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.SnsfillEventInfoListener");
        } else if (snsfillEventInfoEvent instanceof SnsfillEventInfoEvent) {
            hx hxVar = snsfillEventInfoEvent.f52193h;
            gx gxVar = snsfillEventInfoEvent.f52192g;
            hxVar.f213094a = dy3.a.c(gxVar.f212970c, gxVar.f212968a, gxVar.f212969b);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.SnsfillEventInfoListener");
            z16 = true;
        } else {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.SnsfillEventInfoListener", "mismatched event", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.SnsfillEventInfoListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.SnsfillEventInfoListener");
        return z16;
    }
}
