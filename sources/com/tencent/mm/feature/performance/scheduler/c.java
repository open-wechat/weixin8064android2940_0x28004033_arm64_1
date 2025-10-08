package com.tencent.mm.feature.performance.scheduler;

import android.content.Context;
import com.tencent.mm.autogen.events.SchedulerTriggerEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.a3;
import com.tencent.wcdb.core.Database;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import rd5.t0;
import rd5.u0;

@cv4.b
/* loaded from: classes6.dex */
public final class c extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public static c f63732d;

    public static final void aa(c cVar) {
        cVar.getClass();
        m2.j("MicroMsg.BgScheduler", "check for state changed", null);
        for (i0 i0Var : ((LinkedHashMap) m.f63758a).values()) {
            z zVar = i0Var.f63748b;
            if (zVar != null) {
                oh5.g gVarA = oh5.h.a(new b(zVar));
                u uVar = zVar.f63783c;
                kotlin.jvm.internal.o.d(uVar);
                long jCurrentTimeMillis = System.currentTimeMillis();
                oh5.g gVar = u.f63769c;
                r4 r4Var = (r4) ((oh5.n) u.f63769c).getValue();
                String str = uVar.f63771b;
                long jP = jCurrentTimeMillis - r4Var.p(str, 0L);
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                boolean z16 = jP >= TimeUnit.HOURS.toMillis(uVar.f63770a);
                m2.j("MicroMsg.BgScheduler", "check " + str + " is expired: " + z16, null);
                if (z16 && ((Boolean) ((oh5.n) gVarA).getValue()).booleanValue()) {
                    u0 u0Var = t0.f344539d;
                    h0 h0Var = new h0(i0Var);
                    t0 t0Var = (t0) u0Var;
                    t0Var.getClass();
                    i0Var.f63753g = t0Var.j(h0Var, 0L);
                } else if (!((Boolean) ((oh5.n) gVarA).getValue()).booleanValue() && i0Var.f63749c) {
                    de5.c cVar2 = i0Var.f63753g;
                    if (cVar2 != null) {
                        cVar2.cancel(true);
                    }
                    i0Var.f63753g = null;
                    ((t0) t0.f344539d).g(new g0(i0Var, false));
                }
            }
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!pg.a.i("clicfg_mm_bg_task_scheduler_enable", vs4.c.a())) {
            m2.j("MicroMsg.BgScheduler", "BgScheduler disabled", null);
            return;
        }
        try {
            a3.f199467a.b(-1L, Database.DictDefaultMatchValue, false);
        } catch (IllegalArgumentException e16) {
            m2.n("MicroMsg.BgScheduler", e16, e16.getMessage(), new Object[0]);
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.BgScheduler", "onCreate", null);
        f63732d = this;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!pg.a.i("clicfg_mm_bg_task_scheduler_enable", vs4.c.a())) {
            m2.j("MicroMsg.BgScheduler", "BgScheduler disabled", null);
            return;
        }
        m2.j("MicroMsg.BgScheduler", "BgScheduler init", null);
        if (!com.tencent.mm.sdk.platformtools.a3.q() && com.tencent.mm.sdk.platformtools.a3.s()) {
            Map map = m.f63758a;
            m2.j("MicroMsg.BgScheduler", "forceCancelTask", null);
            for (i0 i0Var : ((LinkedHashMap) m.f63758a).values()) {
                de5.c cVar = i0Var.f63753g;
                if (cVar != null) {
                    cVar.cancel(true);
                }
                i0Var.f63753g = null;
                ((t0) t0.f344539d).g(new g0(i0Var, true));
            }
            u0 u0Var = t0.f344539d;
            a aVar = new a(this);
            long millis = TimeUnit.MINUTES.toMillis(30L);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.w(aVar, millis, null);
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            new IListener<SchedulerTriggerEvent>(b0Var) { // from class: com.tencent.mm.feature.performance.scheduler.BgSchedulerFeatureService$initRunOnPush$2
                {
                    this.__eventId = 1335927789;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    SchedulerTriggerEvent event = (SchedulerTriggerEvent) iEvent;
                    kotlin.jvm.internal.o.g(event, "event");
                    m2.j("MicroMsg.BgScheduler", "check when device state changed, source = " + event.f52087g.f212744a, null);
                    c.aa(this.f63728d);
                    return false;
                }
            }.alive();
        }
    }
}
