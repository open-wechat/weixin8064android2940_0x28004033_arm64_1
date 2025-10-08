package t90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes4.dex */
public class s5 extends com.tencent.mm.sdk.event.n {
    public s5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsFileCollectListener");
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsFileCollectListener");
        if (rg0.j1.a()) {
            int i16 = com.tencent.mm.plugin.sns.model.l4.Y;
            SnsMethodCalculate.markStartTimeMs("dumpSnsFile", "com.tencent.mm.plugin.sns.model.SnsCore");
            if (com.tencent.mm.plugin.sns.model.l4.f154647q1) {
                SnsMethodCalculate.markEndTimeMs("dumpSnsFile", "com.tencent.mm.plugin.sns.model.SnsCore");
            } else {
                com.tencent.mm.plugin.sns.model.l4.rd().execute(new com.tencent.mm.plugin.sns.model.y4());
                SnsMethodCalculate.markEndTimeMs("dumpSnsFile", "com.tencent.mm.plugin.sns.model.SnsCore");
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsFileCollectListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsFileCollectListener", "SnsFileCollectEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsFileCollectListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.SnsFileCollectListener");
        return false;
    }
}
