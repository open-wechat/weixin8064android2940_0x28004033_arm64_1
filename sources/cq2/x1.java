package cq2;

import com.tencent.mm.autogen.events.SupportFingerPrintEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class x1 extends com.tencent.mm.sdk.event.n {
    public x1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SupportFingerPrintEvent supportFingerPrintEvent = (SupportFingerPrintEvent) iEvent;
        if (!rg0.j1.a()) {
            m2.e("MicroMsg.SupportFingerPrintEventListener", "SupportFingerPrintEventListener account is not ready", null);
            return false;
        }
        if (!(supportFingerPrintEvent instanceof SupportFingerPrintEvent)) {
            return false;
        }
        m2.j("MicroMsg.SupportFingerPrintEventListener", "handle SupportFingerPrintEvent", null);
        m2.j("MicroMsg.SupportFingerPrintEventListener", "isSupportFP is " + ((dq2.o) rg0.j1.s(dq2.o.class)).u8(a3.f181960a), null);
        supportFingerPrintEvent.getClass();
        Runnable runnable = supportFingerPrintEvent.f181874d;
        if (runnable != null) {
            runnable.run();
        }
        return true;
    }
}
