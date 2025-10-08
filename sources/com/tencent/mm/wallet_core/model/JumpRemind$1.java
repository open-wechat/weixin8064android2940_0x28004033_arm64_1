package com.tencent.mm.wallet_core.model;

import com.tencent.mm.autogen.events.WxPayGdprResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
class JumpRemind$1 extends IListener<WxPayGdprResultEvent> {

    /* renamed from: d */
    public final /* synthetic */ p0 f200487d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JumpRemind$1(p0 p0Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f200487d = p0Var;
        this.__eventId = -553207673;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        m2.j("MicroMsg.JumpRemind", "WxPayGdprResultEvent result", null);
        p0 p0Var = this.f200487d;
        p0Var.f200613i = true;
        x3.h(new g0(this, (WxPayGdprResultEvent) iEvent));
        p0Var.f200615k.dead();
        return false;
    }
}
