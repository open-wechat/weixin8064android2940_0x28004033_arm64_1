package ut;

import com.tencent.mm.autogen.events.AggressiveCleanCacheEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes5.dex */
public final class i1 extends com.tencent.mm.sdk.event.n {
    public i1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AggressiveCleanCacheEvent event = (AggressiveCleanCacheEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        com.tencent.mm.sdk.platformtools.m2.j("RoamAggressiveCleanEventListener", "aggressiveCleanEventListener: has trigger aggressive clean", null);
        ((rd5.t0) rd5.t0.f344539d).p(h1.f375486d);
        return true;
    }
}
