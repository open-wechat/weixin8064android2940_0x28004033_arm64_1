package b90;

import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes6.dex */
public class u1 extends com.tencent.mm.sdk.event.n {
    public u1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ((rd5.t0) rd5.t0.f344539d).h(new a90.i(), "SIRWorker");
        return false;
    }
}
