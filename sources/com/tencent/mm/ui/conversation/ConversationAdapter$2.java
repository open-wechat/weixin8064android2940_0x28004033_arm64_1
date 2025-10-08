package com.tencent.mm.ui.conversation;

import com.tencent.mm.autogen.events.BackupResetAccUinEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes7.dex */
class ConversationAdapter$2 extends IListener<BackupResetAccUinEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f194367d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationAdapter$2(o2 o2Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f194367d = o2Var;
        this.__eventId = -991574716;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        o2 o2Var = this.f194367d;
        o2Var.f195030y = true;
        o2Var.f195029x = true;
        return false;
    }
}
