package tz;

import com.tencent.mm.autogen.events.SessionEdgeScriptChangeEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        pw1.n nVarDa = pw1.n.da();
        nVarDa.f331245g.post(new pw1.l(nVarDa, (SessionEdgeScriptChangeEvent) iEvent));
        return false;
    }
}
