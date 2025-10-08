package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.ka;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/finder/feed/model/FinderSnsHeaderLoader$feedUpdateListener$1", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/FeedUpdateEvent;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderSnsHeaderLoader$feedUpdateListener$1 extends IListener<FeedUpdateEvent> {
    public FinderSnsHeaderLoader$feedUpdateListener$1(c8 c8Var, com.tencent.mm.app.b0 b0Var) {
        super(b0Var);
        this.__eventId = 439877283;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        ka kaVar = event.f51600g;
        if (kaVar.f213389a != 0 && kaVar.f213392d == 1 && kaVar.f213390b == 8) {
            throw null;
        }
        return false;
    }
}
