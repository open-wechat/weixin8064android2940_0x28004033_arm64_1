package cq2;

import com.tencent.mm.autogen.events.ReleaseFingerPrintAuthEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class j1 extends com.tencent.mm.sdk.event.n {
    public j1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ReleaseFingerPrintAuthEvent releaseFingerPrintAuthEvent = (ReleaseFingerPrintAuthEvent) iEvent;
        if (!rg0.j1.a()) {
            m2.e("MicroMsg.ReleaseFingerPrintAuthEventListener", "ReleaseFingerPrintAuthEventListener account is not ready", null);
            return false;
        }
        if (!(releaseFingerPrintAuthEvent instanceof ReleaseFingerPrintAuthEvent)) {
            return false;
        }
        m2.j("MicroMsg.ReleaseFingerPrintAuthEventListener", "handle ReleaseFingerPrintAuthEventListener", null);
        ((dq2.o) rg0.j1.s(dq2.o.class)).cancel();
        return true;
    }
}
