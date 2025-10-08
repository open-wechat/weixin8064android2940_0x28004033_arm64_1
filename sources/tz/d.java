package tz;

import com.tencent.mm.autogen.events.SessionEdgeSqlChangeEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public class d extends com.tencent.mm.sdk.event.n {
    public d() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        pw1.n nVarDa = pw1.n.da();
        nVarDa.f331245g.post(new pw1.m(nVarDa, (SessionEdgeSqlChangeEvent) iEvent));
        return false;
    }
}
