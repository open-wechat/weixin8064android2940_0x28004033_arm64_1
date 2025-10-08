package com.tencent.mm.ui.chatting;

import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes7.dex */
class AutoPlay$3 extends IListener<RevokeMsgEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f186521d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoPlay$3(w0 w0Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f186521d = w0Var;
        this.__eventId = 675629679;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        if (this.f186521d.f193241i != ((RevokeMsgEvent) iEvent).f52060g.f212649a) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new z0(this));
        return false;
    }
}
