package com.tencent.mm.ui;

import com.tencent.mm.autogen.events.JDSysMsgNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes9.dex */
class MainTabUnreadMgr$2 extends IListener<JDSysMsgNotifyEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yd f185368d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainTabUnreadMgr$2(yd ydVar, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f185368d = ydVar;
        this.__eventId = 1450669203;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        ol.j.f320412g.a(new ke(this));
        return true;
    }
}
