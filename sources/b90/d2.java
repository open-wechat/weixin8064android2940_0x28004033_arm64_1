package b90;

import com.tencent.mm.autogen.events.ReportTuringOwnerDataEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes6.dex */
public class d2 extends com.tencent.mm.sdk.event.n {
    public d2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ((ReportTuringOwnerDataEvent) iEvent).f52038g.getClass();
        ((rd5.t0) rd5.t0.f344539d).h(new a90.k(null), "SIRWorker");
        return false;
    }
}
