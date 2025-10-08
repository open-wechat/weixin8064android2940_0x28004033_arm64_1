package com.tencent.mm.modelsimple;

import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.autogen.events.CoreNetworkReadyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;

/* loaded from: classes10.dex */
public class a extends com.tencent.matrix.lifecycle.g {
    public a(c cVar) {
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        m2.j("MicroMsg.AppBgFgService", "fg at launch", null);
        final Runnable runnable = new Runnable() { // from class: com.tencent.mm.modelsimple.a$$a
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.f67141d;
                aVar.getClass();
                rg0.j1.i().m(new b(aVar));
            }
        };
        if (n8.e() == null || n8.e().f66669d == null || n8.e().f66669d.B() == null) {
            m2.j("MicroMsg.AppBgFgService", "wait for core network", null);
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            new IListener<CoreNetworkReadyEvent>(this, b0Var) { // from class: com.tencent.mm.modelsimple.AppBgFgService$1$2
                {
                    this.__eventId = 1756740982;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    m2.j("MicroMsg.AppBgFgService", "core network ready callback", null);
                    runnable.run();
                    dead();
                    return false;
                }
            }.alive();
        } else {
            m2.j("MicroMsg.AppBgFgService", "core network ready", null);
            runnable.run();
        }
        AppExplicitBackgroundOwner.INSTANCE.removeLifecycleCallback(this);
    }
}
