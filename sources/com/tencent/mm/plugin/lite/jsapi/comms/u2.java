package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes8.dex */
public class u2 {

    /* renamed from: a, reason: collision with root package name */
    public String f135174a;

    /* renamed from: b, reason: collision with root package name */
    public yr.a4 f135175b;

    /* renamed from: c, reason: collision with root package name */
    public final IListener f135176c;

    public u2() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f135176c = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.plugin.lite.jsapi.comms.LiteAppJsApiLaunchMiniProgram$LiteAppLifeCycleListener$1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((LiteAppLifeCycleEvent) iEvent).f51815g.f214096a != 3) {
                    return false;
                }
                dead();
                u2 u2Var = this.f134986d;
                com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiLaunchMiniProgram", "remove app data callback. appId: %s", u2Var.f135174a);
                ((t51.s) ((yr.b4) bv4.n0.c(yr.b4.class))).fa(u2Var.f135174a, u2Var.f135175b);
                return false;
            }
        };
    }
}
