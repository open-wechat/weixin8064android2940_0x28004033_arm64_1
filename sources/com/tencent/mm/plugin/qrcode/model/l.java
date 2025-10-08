package com.tencent.mm.plugin.qrcode.model;

import com.tencent.mm.app.b0;
import com.tencent.mm.plugin.appbrand.service.AppBrandUIEnterAnimationCompleteEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import go3.p;
import j11.z0;

/* loaded from: classes9.dex */
public class l implements z0 {

    /* renamed from: a */
    public final /* synthetic */ n f145749a;

    public l(n nVar) {
        this.f145749a = nVar;
    }

    @Override // j11.z0
    public void a() {
    }

    @Override // j11.z0
    public void b() {
        m2.s("MicroMsg.scanner.GetA8KeyRedirect", "onAppBrandPreconditionError", null);
        ((p) ((h) this.f145749a).f145746a).z(false);
    }

    @Override // j11.z0
    public void c(String str) {
    }

    @Override // j11.z0
    public void d() {
        m2.j("MicroMsg.scanner.GetA8KeyRedirect", "onAppBrandUIEnter", null);
        final b0 b0Var = b0.f50648d;
        IListener<AppBrandUIEnterAnimationCompleteEvent> iListener = new IListener<AppBrandUIEnterAnimationCompleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.qrcode.model.GetA8KeyRedirect$8$1
            {
                this.__eventId = 551436157;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                m2.j("MicroMsg.scanner.GetA8KeyRedirect", "AppBrandUIEnterAnimationCompleteEvent callback", null);
                ((p) ((h) this.f145730d.f145749a).f145746a).z(false);
                IListener iListener2 = o.f145751b;
                if (iListener2 == null) {
                    return true;
                }
                iListener2.dead();
                o.f145751b = null;
                return true;
            }
        };
        o.f145751b = iListener;
        iListener.alive();
    }

    @Override // j11.z0
    public void e(boolean z16) {
    }
}
