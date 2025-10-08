package com.tencent.mm.storage;

import com.tencent.mm.autogen.events.AggressiveCleanCacheEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes4.dex */
public final class t9 extends com.tencent.mm.sdk.event.n {
    public t9() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AggressiveCleanCacheEvent event = (AggressiveCleanCacheEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackgroundVideoAggressiveCleanEventListener", "aggressiveCleanEventListener: has trigger aggressive clean", null);
        v55.j0 j0Var = v55.j0.f378925a;
        if (!j0Var.a() || !j0Var.b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackgroundVideoAggressiveCleanEventListener", "entrance is close", null);
            return true;
        }
        ug0.i iVar = ug0.k.f372754h;
        if (((q7) iVar.a(q7.class)).L2() == null) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackgroundVideoAggressiveCleanEventListener", "exist old db need to create new db", null);
        ((q7) iVar.a(q7.class)).onCleared();
        v7.f183842a.a();
        return true;
    }
}
