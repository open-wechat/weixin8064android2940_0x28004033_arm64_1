package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.autogen.events.AppBrandNotifyMessageStatusChangedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes7.dex */
class ChattingAppBrandNotifyComponent$1 extends IListener<AppBrandNotifyMessageStatusChangedEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f186914d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChattingAppBrandNotifyComponent$1(i2 i2Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f186914d = i2Var;
        this.__eventId = -1390647424;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        nx4.c cVar = this.f186914d.f186947d;
        if (cVar == null) {
            return true;
        }
        cVar.g().runOnUiThread(new h2(this));
        return true;
    }
}
