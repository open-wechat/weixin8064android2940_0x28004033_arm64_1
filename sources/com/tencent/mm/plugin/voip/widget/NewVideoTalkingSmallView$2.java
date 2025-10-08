package com.tencent.mm.plugin.voip.widget;

import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
class NewVideoTalkingSmallView$2 extends IListener<LogoutEvent> {

    /* renamed from: d */
    public final /* synthetic */ e f167056d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewVideoTalkingSmallView$2(e eVar, y yVar) {
        super(yVar);
        this.f167056d = eVar;
        this.__eventId = 276997888;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        if (!(((LogoutEvent) iEvent) instanceof LogoutEvent)) {
            return false;
        }
        m2.j("MicroMsg.Voip.NewVideoTalkingSmallView", "summerkick LogoutEvent thread name[%s]", Thread.currentThread().getName());
        x3.h(new g(this));
        return false;
    }
}
