package tz;

import com.tencent.mm.autogen.events.NewEdgeScriptUpdateEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public class h0 extends com.tencent.mm.sdk.event.n {
    public h0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        pw1.n nVarDa = pw1.n.da();
        nVarDa.f331245g.post(new pw1.h(nVarDa, (NewEdgeScriptUpdateEvent) iEvent));
        return false;
    }
}
