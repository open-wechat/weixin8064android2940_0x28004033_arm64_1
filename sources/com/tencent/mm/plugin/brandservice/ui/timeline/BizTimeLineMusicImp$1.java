package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes.dex */
class BizTimeLineMusicImp$1 extends IListener<MusicPlayerEvent> {
    public BizTimeLineMusicImp$1(j3 j3Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.__eventId = -1155728636;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        int i16 = ((MusicPlayerEvent) iEvent).f51857g.f213155a;
        if (i16 == 0 || i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4 || i16 == 7) {
            throw null;
        }
        return false;
    }
}
