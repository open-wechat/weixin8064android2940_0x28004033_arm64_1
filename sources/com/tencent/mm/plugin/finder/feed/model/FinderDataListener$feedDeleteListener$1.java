package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/finder/feed/model/FinderDataListener$feedDeleteListener$1", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/FeedDeleteEvent;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FinderDataListener$feedDeleteListener$1 extends IListener<FeedDeleteEvent> {
    public FinderDataListener$feedDeleteListener$1(p0 p0Var, com.tencent.mm.app.b0 b0Var) {
        super(b0Var);
        this.__eventId = -108499199;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        ah0.v.V(new o0(event, null));
        return false;
    }
}
