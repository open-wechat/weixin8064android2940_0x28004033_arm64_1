package sz;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class r0 extends com.tencent.mm.sdk.event.n {
    public r0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        com.tencent.mm.plugin.expt.pageflow.l lVarDa = com.tencent.mm.plugin.expt.pageflow.l.da();
        lVarDa.getClass();
        m2.j("MicroMsg.MMPageFlowService", "manual force login", null);
        if (!lVarDa.f94271d) {
            lVarDa.f94271d = true;
            xx1.b.f(105, null, 0, System.currentTimeMillis());
            xx1.b.d().g(7);
            kx1.a.b(7);
        }
        return false;
    }
}
