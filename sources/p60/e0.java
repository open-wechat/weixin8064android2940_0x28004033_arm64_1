package p60;

import com.tencent.mm.autogen.events.GetOpenImUrlEvent;
import com.tencent.mm.sdk.event.IEvent;
import rg0.j1;

/* loaded from: classes6.dex */
public class e0 extends com.tencent.mm.sdk.event.n {
    public e0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ((GetOpenImUrlEvent) iEvent).f51753g.getClass();
        j1.i();
        j1.n().f345592b.g(new ox0.a0(null));
        return true;
    }
}
