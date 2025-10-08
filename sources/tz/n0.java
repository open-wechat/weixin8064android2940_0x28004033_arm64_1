package tz;

import com.tencent.mm.autogen.events.NewEdgeSqlUpdateEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public class n0 extends com.tencent.mm.sdk.event.n {
    public n0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        pw1.n nVarDa = pw1.n.da();
        nVarDa.f331245g.post(new pw1.j(nVarDa, (NewEdgeSqlUpdateEvent) iEvent));
        return false;
    }
}
