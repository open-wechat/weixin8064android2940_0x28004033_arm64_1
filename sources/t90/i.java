package t90;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public class i extends com.tencent.mm.sdk.event.n {
    public i() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.DumpSnsListener");
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.feature.sns.listener.DumpSnsListener");
        if (rg0.j1.a()) {
            rg0.j1.i();
            String strH = rg0.j1.u().h();
            String strD = vj0.b.D();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DumpSnsListener", "dump %s", strD);
            w6.h(strD + "sns.dump");
            w6.c(strH + "SnsMicroMsg.db", strD + "sns.dump");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.DumpSnsListener");
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DumpSnsListener", "DumpSnsEvent arrived before account was ready, ignore it.", null);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.DumpSnsListener");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.feature.sns.listener.DumpSnsListener");
        return false;
    }
}
