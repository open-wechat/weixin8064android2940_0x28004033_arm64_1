package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.autogen.events.ShouldRescanMessagesEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes9.dex */
class FTS5SearchMessageLogic$3 extends IListener<ShouldRescanMessagesEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f129243d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FTS5SearchMessageLogic$3(e2 e2Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f129243d = e2Var;
        this.__eventId = -224286085;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        ((com.tencent.mm.plugin.fts.t) this.f129243d.f129293e).b(65574, new n1(this));
        return false;
    }
}
