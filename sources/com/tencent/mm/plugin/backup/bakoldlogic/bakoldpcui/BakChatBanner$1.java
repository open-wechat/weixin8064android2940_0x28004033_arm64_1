package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import com.tencent.mm.autogen.events.PCManagerBakEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import rd5.t0;

/* loaded from: classes14.dex */
class BakChatBanner$1 extends IListener<PCManagerBakEvent> {

    /* renamed from: d */
    public final /* synthetic */ e f87061d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BakChatBanner$1(e eVar, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f87061d = eVar;
        this.__eventId = 1255753272;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        ((t0) t0.f344539d).B(new a(this));
        return false;
    }
}
