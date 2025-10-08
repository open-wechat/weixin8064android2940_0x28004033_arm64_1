package com.tencent.mm.wallet_core.model;

import com.tencent.mm.autogen.events.WebViewUIDestroyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
class JumpRemind$2 extends IListener<WebViewUIDestroyEvent> {

    /* renamed from: d */
    public final /* synthetic */ p0 f200488d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JumpRemind$2(p0 p0Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f200488d = p0Var;
        this.__eventId = -1681666147;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        m2.j("MicroMsg.JumpRemind", "WebViewUIDestroyEvent close", null);
        this.f200488d.f200616l.dead();
        x3.i(new h0(this), 200L);
        return false;
    }
}
