package com.tencent.mm.ui.conversation;

import com.tencent.mm.autogen.events.RefreshMainUIMultitalkIconEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes9.dex */
class RefreshHelper$3 extends IListener<RefreshMainUIMultitalkIconEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gb f194492d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshHelper$3(gb gbVar, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f194492d = gbVar;
        this.__eventId = -893558668;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        if (this.f194492d.f194820e == null) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new xa(this));
        return true;
    }
}
