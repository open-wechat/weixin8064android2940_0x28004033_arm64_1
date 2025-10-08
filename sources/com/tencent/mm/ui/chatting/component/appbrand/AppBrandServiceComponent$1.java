package com.tencent.mm.ui.chatting.component.appbrand;

import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.OnWxaOptionsChangedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import dl.in;

/* loaded from: classes7.dex */
class AppBrandServiceComponent$1 extends IListener<OnWxaOptionsChangedEvent> {

    /* renamed from: d */
    public final /* synthetic */ f f186998d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandServiceComponent$1(f fVar, y yVar) {
        super(yVar);
        this.f186998d = fVar;
        this.__eventId = 495598387;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        OnWxaOptionsChangedEvent onWxaOptionsChangedEvent = (OnWxaOptionsChangedEvent) iEvent;
        in inVar = onWxaOptionsChangedEvent.f51935g;
        if (inVar == null || inVar.f213171a == null) {
            m2.e("MicroMsg.AppBrandServiceComponent", "OnWxaOptionsChangedEvent event is empty", null);
            return false;
        }
        f fVar = this.f186998d;
        fVar.f187020d.v();
        in inVar2 = onWxaOptionsChangedEvent.f51935g;
        if (inVar2.f213171a.equals(fVar.f187020d.v())) {
            fVar.f187014q = (inVar2.f213172b & 2) > 0;
            x3.h(new a(this));
        }
        return true;
    }
}
