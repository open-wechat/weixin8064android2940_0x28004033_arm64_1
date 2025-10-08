package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public final class e extends com.tencent.mm.sdk.event.n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        com.tencent.luggage.sdk.processes.r rVar;
        BeforeAggressiveCleanCacheEvent event = (BeforeAggressiveCleanCacheEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        int i16 = event.f51346g.f213888a;
        boolean z16 = (i16 & 1) != 0;
        boolean z17 = (i16 & 8) != 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandBeforeAggressiveCleanCacheEventListener", "received clean event, flag is " + event.f51346g.f213888a + ", is system " + z16 + ", is appbrand: " + z17, null);
        if (z16 || z17) {
            if (bv4.n0.h(vb.class)) {
                ((vb) bv4.n0.c(vb.class)).waitFor();
            }
            synchronized (com.tencent.luggage.sdk.processes.r.f29197e) {
                rVar = com.tencent.luggage.sdk.processes.r.f29198f;
                if (rVar == null) {
                    kotlin.jvm.internal.o.o("INSTANCE_");
                    throw null;
                }
            }
            rVar.q(com.tencent.luggage.sdk.processes.c.f29150h);
        }
        return false;
    }
}
