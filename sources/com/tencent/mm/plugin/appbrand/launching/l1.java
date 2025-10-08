package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.autogen.events.CoreAccountInitializationNotifiedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes8.dex */
public class l1 implements sg0.t {

    /* renamed from: d */
    public final /* synthetic */ String f79877d;

    /* renamed from: e */
    public final /* synthetic */ String f79878e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f79879f;

    /* renamed from: g */
    public final /* synthetic */ x2 f79880g;

    /* renamed from: h */
    public final /* synthetic */ int f79881h;

    /* renamed from: i */
    public final /* synthetic */ int f79882i;

    /* renamed from: m */
    public final /* synthetic */ AppBrandPrepareTask$PrepareParams f79883m;

    public l1(m1 m1Var, String str, String str2, com.tencent.mm.ipcinvoker.r rVar, x2 x2Var, int i16, int i17, AppBrandPrepareTask$PrepareParams appBrandPrepareTask$PrepareParams) {
        this.f79877d = str;
        this.f79878e = str2;
        this.f79879f = rVar;
        this.f79880g = x2Var;
        this.f79881h = i16;
        this.f79882i = i17;
        this.f79883m = appBrandPrepareTask$PrepareParams;
    }

    @Override // sg0.t
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "PrepareCall#invoke onMMKernelStartupDone username[%s] appId[%s]", this.f79877d, this.f79878e);
        rg0.y1 y1Var = rg0.j1.i().f345513a.f345606g;
        y1Var.getClass();
        z55.b bVar = new z55.b(this, y1Var);
        synchronized (y1Var) {
            y1Var.f442006d.remove(bVar);
        }
        boolean zN = rg0.j1.b().n();
        boolean zS = rg0.m.s();
        if (zN && !zS) {
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            IListener<CoreAccountInitializationNotifiedEvent> iListener = new IListener<CoreAccountInitializationNotifiedEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.launching.AppBrandPrepareTask$PrepareCall$2$2
                {
                    this.__eventId = 19430116;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    if (((CoreAccountInitializationNotifiedEvent) iEvent) != null) {
                        dead();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "prepareCall account notifyAllDone, start real prepare", null);
                    }
                    this.f79506d.f79880g.m();
                    return false;
                }
            };
            if (rg0.j1.b().f345558p) {
                iListener.callback(null);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "prepareCall account not notifyAllDone yet, wait for it", null);
                iListener.alive();
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "prepareCall, startup done, hasLogin %B, hold %B", Boolean.valueOf(zN), Boolean.valueOf(zS));
        com.tencent.mm.sdk.platformtools.x3.h(new k1(this));
        com.tencent.mm.ipcinvoker.r rVar = this.f79879f;
        if (rVar != null) {
            AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult = new AppBrandPrepareTask$PrepareResult();
            appBrandPrepareTask$PrepareResult.f79512d = o1.EVENT_KILL_CLIENT_PROCESS;
            rVar.a(appBrandPrepareTask$PrepareResult);
        }
    }

    @Override // sg0.t
    public void g(boolean z16) {
        rg0.y1 y1Var = rg0.j1.i().f345513a.f345606g;
        y1Var.getClass();
        z55.b bVar = new z55.b(this, y1Var);
        synchronized (y1Var) {
            y1Var.f442006d.remove(bVar);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "kernel onExit(%b), kill prepare process appId[%s] type[%d] scene[%d] sessionId[%s]", Boolean.valueOf(z16), this.f79878e, Integer.valueOf(this.f79881h), Integer.valueOf(this.f79882i), this.f79883m.f79509f.f28806v);
        com.tencent.mm.ipcinvoker.r rVar = this.f79879f;
        if (rVar != null) {
            AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult = new AppBrandPrepareTask$PrepareResult();
            appBrandPrepareTask$PrepareResult.f79512d = o1.EVENT_KILL_CLIENT_PROCESS;
            rVar.a(appBrandPrepareTask$PrepareResult);
        }
    }
}
