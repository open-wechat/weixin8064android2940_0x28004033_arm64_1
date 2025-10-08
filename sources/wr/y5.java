package wr;

import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.TraceOperationEvent;
import com.tencent.mm.booter.NotifyReceiver;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes11.dex */
public class y5 extends com.tencent.mm.sdk.event.n {
    public y5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        n7 n7Var = n7.f50963f;
        if (((TraceOperationEvent) iEvent).f52239g.f212525a != 3) {
            return false;
        }
        NotifyReceiver.c();
        return false;
    }
}
