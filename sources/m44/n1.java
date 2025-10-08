package m44;

import com.tencent.mm.autogen.events.InitEndEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes5.dex */
public class n1 extends com.tencent.mm.sdk.event.n {
    public n1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (((InitEndEvent) iEvent).f51788g.f213994a) {
            l44.a0.getService().Ee(false);
        }
        return false;
    }
}
