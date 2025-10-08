package sl1;

import bv4.n0;
import com.tencent.mm.autogen.events.BypNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class e extends com.tencent.mm.sdk.event.n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BypNotifyEvent event = (BypNotifyEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        nl1.l lVar = ((nl1.d) ((ol1.t) n0.c(ol1.t.class))).f312646d;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("syncExtension");
            throw null;
        }
        LinkedList selector = event.f51367g.f213457a.f397475d;
        kotlin.jvm.internal.o.f(selector, "selector");
        nl1.l.b(lVar, selector, nl1.g.f312653g, false, 0, 12, null);
        return true;
    }
}
