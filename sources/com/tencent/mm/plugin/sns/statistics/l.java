package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.autogen.events.AggressiveCleanCacheEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import js0.g8;

/* loaded from: classes4.dex */
public final class l extends com.tencent.mm.sdk.event.n {
    public l() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListener");
        AggressiveCleanCacheEvent event = (AggressiveCleanCacheEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListener");
        kotlin.jvm.internal.o.g(event, "event");
        m2.j("MicroMsg.BackgroundVideoAggressiveCleanEventListener", "aggressiveCleanEventListener: has trigger aggressive clean", null);
        d dVar = d.f155086a;
        boolean zG = dVar.g();
        ug0.i iVar = ug0.k.f372754h;
        if (zG || dVar.h()) {
            oc4.x xVar = (oc4.x) ((rr4.f) bv4.n0.c(rr4.f.class));
            xVar.getClass();
            if (((rc4.c) iVar.a(rc4.c.class)).L2() != null) {
                m2.j(xVar.f317919d, "exist old db need to create new db", null);
                ((rc4.c) iVar.a(rc4.c.class)).onCleared();
                rc4.e.f344350a.b();
            }
        }
        ((fs0.g) bv4.n0.c(fs0.g.class)).getClass();
        if (ps0.o.f330478a.c()) {
            g8 g8Var = (g8) ((zj0.o0) bv4.n0.c(zj0.o0.class));
            g8Var.getClass();
            if (((ts0.b) iVar.a(ts0.b.class)).L2() != null) {
                m2.j(g8Var.f283510d, "exist old db need to create new db", null);
                ((ts0.b) iVar.a(ts0.b.class)).onCleared();
                ts0.d.f366763a.b();
            }
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListener");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsAggressiveCleanEventListener");
        return true;
    }
}
