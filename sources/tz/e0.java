package tz;

import com.tencent.mm.autogen.events.NewEdgeScriptDeleteEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public class e0 extends com.tencent.mm.sdk.event.n {
    public e0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        pw1.n nVarDa = pw1.n.da();
        nVarDa.f331245g.post(new pw1.i(nVarDa, (NewEdgeScriptDeleteEvent) iEvent));
        return false;
    }
}
