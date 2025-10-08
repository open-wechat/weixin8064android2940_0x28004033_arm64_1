package uz2;

import com.tencent.mm.autogen.events.FinderSyncEvent;
import com.tencent.mm.sdk.event.IEvent;
import dz0.w6;

/* loaded from: classes8.dex */
public final class n0 extends com.tencent.mm.sdk.event.n {
    public n0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FinderSyncEvent event = (FinderSyncEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        event.f51672g.getClass();
        ((w6) bv4.n0.c(w6.class)).N.e(289389053, 3);
        return true;
    }
}
