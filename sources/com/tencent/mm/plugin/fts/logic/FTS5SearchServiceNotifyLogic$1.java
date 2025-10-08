package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.autogen.events.ShouldRescanMessagesEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes9.dex */
class FTS5SearchServiceNotifyLogic$1 extends IListener<ShouldRescanMessagesEvent> {

    /* renamed from: d */
    public final /* synthetic */ x2 f129245d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FTS5SearchServiceNotifyLogic$1(x2 x2Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f129245d = x2Var;
        this.__eventId = -224286085;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        ((com.tencent.mm.plugin.fts.t) this.f129245d.f129495e).b(65574, new k2(this));
        return false;
    }
}
