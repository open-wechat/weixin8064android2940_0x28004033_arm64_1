package com.tencent.mm.plugin.game.luggage.liteapp;

import android.content.Context;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import gj4.e;
import zc.l0;

/* loaded from: classes6.dex */
public class c implements zc.a {

    /* renamed from: d, reason: collision with root package name */
    public Context f131397d;

    /* renamed from: e, reason: collision with root package name */
    public l0 f131398e;

    public c(Context context, Class cls, e eVar) {
        final b0 b0Var = b0.f50648d;
        IListener<LiteAppLifeCycleEvent> iListener = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.luggage.liteapp.LiteLuggageService$1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                c cVar = this.f131393d;
                cVar.f131398e.a();
                cVar.f131397d = null;
                cVar.f131398e = null;
                dead();
                return false;
            }
        };
        this.f131397d = context;
        this.f131398e = new b(context, cls, eVar);
        iListener.alive();
    }

    @Override // zc.a
    public Context getContext() {
        return this.f131397d;
    }

    @Override // zc.a
    public l0 getRuntime() {
        return this.f131398e;
    }
}
