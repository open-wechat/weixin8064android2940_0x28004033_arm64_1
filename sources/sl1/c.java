package sl1;

import bv4.n0;
import com.tencent.mm.autogen.events.BypNewSyncEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes9.dex */
public final class c extends com.tencent.mm.sdk.event.n {
    public c() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BypNewSyncEvent event = (BypNewSyncEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        nl1.l lVar = ((nl1.d) ((ol1.t) n0.c(ol1.t.class))).f312646d;
        if (lVar != null) {
            nl1.l.b(lVar, nl1.a.f312643b, nl1.g.f312652f, false, 0, 12, null);
            return true;
        }
        kotlin.jvm.internal.o.o("syncExtension");
        throw null;
    }
}
