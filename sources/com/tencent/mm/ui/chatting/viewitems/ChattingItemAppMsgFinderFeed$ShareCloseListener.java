package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.autogen.events.FinderShareCloseEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes.dex */
public class ChattingItemAppMsgFinderFeed$ShareCloseListener extends IListener<FinderShareCloseEvent> {
    public ChattingItemAppMsgFinderFeed$ShareCloseListener() {
        super(com.tencent.mm.app.b0.f50648d);
        this.__eventId = -493502581;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        dead();
        ((FinderShareCloseEvent) iEvent).f51668g.getClass();
        throw null;
    }
}
