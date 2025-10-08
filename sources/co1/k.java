package co1;

import com.tencent.mm.autogen.events.InitEndEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import nt0.s1;

/* loaded from: classes5.dex */
public class k extends n {
    public k() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (!((InitEndEvent) iEvent).f51788g.f213994a) {
            return false;
        }
        s1.b(true);
        return false;
    }
}
