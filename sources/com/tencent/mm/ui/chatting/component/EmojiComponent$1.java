package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.autogen.events.AppEmojiMsgProgressEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes7.dex */
class EmojiComponent$1 extends IListener<AppEmojiMsgProgressEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t7 f186915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiComponent$1(t7 t7Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f186915d = t7Var;
        this.__eventId = -1339190943;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        AppEmojiMsgProgressEvent appEmojiMsgProgressEvent = (AppEmojiMsgProgressEvent) iEvent;
        nx4.c cVar = this.f186915d.f186947d;
        if (cVar == null) {
            return false;
        }
        if (appEmojiMsgProgressEvent.f51333g.f212267c == 1) {
            cVar.p().post(new n7(this));
            return false;
        }
        cVar.p().post(new o7(this, appEmojiMsgProgressEvent));
        return false;
    }
}
