package b90;

import com.tencent.mm.autogen.events.ActivateEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public class f1 extends com.tencent.mm.sdk.event.n {
    public f1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (((ActivateEvent) iEvent).f51310g.f212526a) {
            return false;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new a90.o(), "SIRWorker");
        return false;
    }
}
