package com.tencent.mm.plugin.appbrand;

import android.app.Application;
import android.content.Context;
import com.tencent.mm.autogen.events.MMTrimMemoryEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/appbrand/AppBrandRuntimeSuspendingWatchDog$watch$1", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/MMTrimMemoryEvent;", "Lr11/g;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandRuntimeSuspendingWatchDog$watch$1 extends IListener<MMTrimMemoryEvent> implements r11.g {

    /* renamed from: d */
    public long f70532d;

    /* renamed from: e */
    public r11.b f70533e;

    /* renamed from: f */
    public final h6 f70534f;

    /* renamed from: g */
    public final AppBrandRuntimeSuspendingWatchDog$watch$1$mmCheckEventListener$1 f70535g;

    /* renamed from: h */
    public final /* synthetic */ k6 f70536h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.tencent.mm.plugin.appbrand.AppBrandRuntimeSuspendingWatchDog$watch$1$mmCheckEventListener$1] */
    public AppBrandRuntimeSuspendingWatchDog$watch$1(final k6 k6Var, com.tencent.mm.app.b0 b0Var) {
        super(b0Var);
        this.f70536h = k6Var;
        this.f70533e = r11.b.FOREGROUND;
        this.f70534f = new h6(k6Var, this);
        final com.tencent.mm.app.b0 b0Var2 = com.tencent.mm.app.b0.f50648d;
        this.f70535g = new IListener<AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent>(b0Var2) { // from class: com.tencent.mm.plugin.appbrand.AppBrandRuntimeSuspendingWatchDog$watch$1$mmCheckEventListener$1
            {
                this.__eventId = 104537351;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent event = (AppBrandRuntimeSuspendingMainProcessTriggerCheckEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                r11.h hVar = k6Var.M;
                r11.b bVarB = hVar != null ? hVar.b() : null;
                int i16 = bVarB == null ? -1 : g6.f73754a[bVarB.ordinal()];
                if (i16 != 1) {
                    if (i16 == 2) {
                        k6Var.M.f341413a.t(r11.u.CHECK_PROCESS_IMPORTANCE, null);
                    }
                } else if (this.d()) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeSuspendingWatchDog", "callback(MainProcessTriggerCheckEvent), runtime(" + k6Var.f70470m + ") suspended but still remaining in memory, enterSuspendTimestamp(" + this.f70532d + ')', null);
                    k6Var.O();
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1761, 4);
                    return false;
                }
                k6 k6Var2 = k6Var;
                if (k6Var2.o0()) {
                    return false;
                }
                ue.b bVar = k6Var2.W;
                if (bVar.f372515c <= 0 || bVar.f372516d < 0) {
                    return false;
                }
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (System.currentTimeMillis() - bVar.f372515c < bVar.f372516d) {
                    return false;
                }
                bVar.f372513a.removeCallbacks(bVar.f372514b);
                bVar.f372514b.run();
                return false;
            }
        };
        k6Var.M.a(this);
        this.__eventId = 708811463;
    }

    @Override // r11.f
    public void a(String appId, r11.b state) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(state, "state");
        int iOrdinal = state.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeSuspendingWatchDog", "onRunningStateChanged(SUSPEND) runtime(" + this.f70536h.f70470m + ')', null);
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                this.f70532d = System.currentTimeMillis();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1761, 10);
            } else if (iOrdinal != 3) {
                this.f70532d = 0L;
            } else {
                dead();
            }
        } else if (r11.b.SUSPEND == this.f70533e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeSuspendingWatchDog", "onRunningStateChanged(FOREGROUND), lastState is SUSPEND, runtime(" + this.f70536h.f70470m + ')', null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(1761, 11);
            if (d()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeSuspendingWatchDog", "onRunningStateChanged(FOREGROUND), lastState is SUSPEND and exceeded timeout limit, runtime(" + this.f70536h.f70470m + ')', null);
                g0Var.y(1761, 12);
            }
        }
        this.f70533e = state;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public void alive() {
        Object objM311constructorimpl;
        h6 h6Var = this.f70534f;
        h6Var.getClass();
        Context applicationContext = com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                application.registerComponentCallbacks(h6Var);
                objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Result.m310boximpl(objM311constructorimpl);
        }
        alive();
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        MMTrimMemoryEvent event = (MMTrimMemoryEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (this.f70536h.M.b() != r11.b.SUSPEND || !d()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeSuspendingWatchDog", "callback(MMTrimMemoryEvent), runtime(" + this.f70536h.f70470m + ") suspended but still remaining in memory, enterSuspendTimestamp(" + this.f70532d + ')', null);
        this.f70536h.O();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1761, 2);
        return false;
    }

    public final boolean d() {
        if (!this.f70536h.n1()) {
            return false;
        }
        long j16 = r0.i0().f258276q * 1000;
        long j17 = this.f70532d;
        if (j17 > 0) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (j17 < System.currentTimeMillis() && System.currentTimeMillis() - this.f70532d > j16) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public void dead() {
        Object objM311constructorimpl;
        h6 h6Var = this.f70534f;
        h6Var.getClass();
        Context applicationContext = com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                application.unregisterComponentCallbacks(h6Var);
                objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Result.m310boximpl(objM311constructorimpl);
        }
        dead();
        super.dead();
    }
}
