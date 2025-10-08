package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import t51.s;
import yr.a4;
import yr.b4;

/* loaded from: classes8.dex */
public class l {

    /* renamed from: a */
    public String f76727a;

    /* renamed from: b */
    public a4 f76728b;

    /* renamed from: c */
    public final IListener f76729c;

    public l() {
        final b0 b0Var = b0.f50648d;
        this.f76729c = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.jsapi.liteapp.JsApiOpenLiteApp$CheckLiteAppTask$LiteAppLifeCycleListener$1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((LiteAppLifeCycleEvent) iEvent).f51815g.f214096a != 3) {
                    return false;
                }
                dead();
                l lVar = this.f76704d;
                m2.j("MicroMsg.JsApiOpenLiteApp", "remove app data callback. waAppId: %s", lVar.f76727a);
                ((s) ((b4) n0.c(b4.class))).fa(lVar.f76727a, lVar.f76728b);
                return false;
            }
        };
    }
}
