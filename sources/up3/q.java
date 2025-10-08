package up3;

import bv4.n0;
import com.tencent.mm.autogen.events.VoipCustomEvent;
import com.tencent.mm.sdk.event.IEvent;
import i90.p0;

/* loaded from: classes5.dex */
public final class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        VoipCustomEvent event = (VoipCustomEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        String str = event.f52285g.f214435a;
        if (kotlin.jvm.internal.o.b(str, "Voip_Init")) {
            ((t) ((p0) n0.c(p0.class))).getClass();
            return false;
        }
        if (!kotlin.jvm.internal.o.b(str, "Voip_End")) {
            return false;
        }
        ((t) ((p0) n0.c(p0.class))).getClass();
        return false;
    }
}
