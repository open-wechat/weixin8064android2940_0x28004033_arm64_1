package com.tencent.mm.roomsdk.model.factory;

import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.OplogServiceResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes7.dex */
class RoomOpLogCallbackFactory$1 extends IListener<OplogServiceResultEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f181767d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoomOpLogCallbackFactory$1(f fVar, y yVar) {
        super(yVar);
        this.f181767d = fVar;
        this.__eventId = 1984241019;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        this.f181767d.f181781h.dead();
        x3.h(new d(this, (OplogServiceResultEvent) iEvent));
        return false;
    }
}
