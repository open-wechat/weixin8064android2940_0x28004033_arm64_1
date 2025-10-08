package b90;

import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes6.dex */
public class l1 extends com.tencent.mm.sdk.event.n {
    public l1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ((rd5.t0) rd5.t0.f344539d).h(new a90.o(), "SIRWorker");
        return false;
    }
}
