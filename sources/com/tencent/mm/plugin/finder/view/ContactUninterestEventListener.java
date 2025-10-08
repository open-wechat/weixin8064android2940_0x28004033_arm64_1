package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.events.FinderUninterestEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/ContactUninterestEventListener;", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/FinderUninterestEvent;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;", "Lsf2/j5;", "feedLoader", "<init>", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class ContactUninterestEventListener extends IListener<FinderUninterestEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final BaseFeedLoader f123051d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactUninterestEventListener(BaseFeedLoader<sf2.j5> feedLoader) {
        super(com.tencent.mm.app.b0.f50648d);
        kotlin.jvm.internal.o.g(feedLoader, "feedLoader");
        this.f123051d = feedLoader;
        this.__eventId = -429918623;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        dl.od odVar;
        FinderUninterestEvent event = (FinderUninterestEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f123051d.getListOfType(BaseFinderFeed.class));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) it.next();
            LinkedList linkedListH = jm2.m1.f281151h.h(baseFinderFeed.getFeedObject().getFeedObject());
            Iterator it5 = linkedListH.iterator();
            FinderCommentInfo finderCommentInfo = null;
            while (true) {
                boolean zHasNext = it5.hasNext();
                odVar = event.f51681g;
                if (!zHasNext) {
                    break;
                }
                FinderCommentInfo finderCommentInfo2 = (FinderCommentInfo) it5.next();
                if (kotlin.jvm.internal.o.b(finderCommentInfo2.getUsername(), odVar.f213761a)) {
                    finderCommentInfo = finderCommentInfo2;
                }
            }
            if (finderCommentInfo != null) {
                linkedListH.remove(finderCommentInfo);
                baseFinderFeed.getFeedObject().setFriendLikeCount(r3.getFriendLikeCount() - 1);
                if (baseFinderFeed.getFeedObject().getFeedObject().getMsgEventFlag() == 1 && finderCommentInfo.getUnreadFlag() == 1 && baseFinderFeed.getFeedObject().getFeedObject().getIncFriendLikeCount() > 0) {
                    FinderObject feedObject = baseFinderFeed.getFeedObject().getFeedObject();
                    feedObject.setIncFriendLikeCount(feedObject.getIncFriendLikeCount() - 1);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.ContactUninterestEventListener", "FinderUninterestEvent " + odVar.f213761a + ", " + baseFinderFeed.getFeedObject().getFeedObject().getIncFriendLikeCount(), null);
                }
                FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
                dl.ka kaVar = feedUpdateEvent.f51600g;
                kaVar.f213390b = 4;
                kaVar.f213389a = baseFinderFeed.getItemId();
                feedUpdateEvent.e();
            }
        }
        return true;
    }
}
