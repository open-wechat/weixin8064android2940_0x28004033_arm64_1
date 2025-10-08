package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.ik;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileQQMusicLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderProfileFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/w6", "com/tencent/mm/plugin/finder/feed/model/x6", "com/tencent/mm/plugin/finder/feed/model/y6", "com/tencent/mm/plugin/finder/feed/model/z6", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderProfileQQMusicLoader extends BaseFinderProfileFeedLoader {

    /* renamed from: d */
    public final int f101729d;

    /* renamed from: e */
    public final String f101730e;

    /* renamed from: f */
    public final String f101731f;

    /* renamed from: g */
    public z6 f101732g;

    /* renamed from: h */
    public w6 f101733h;

    /* renamed from: i */
    public di5.q f101734i;

    /* renamed from: m */
    public final FinderProfileQQMusicLoader$musicPlayEventListener$1 f101735m;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.tencent.mm.plugin.finder.feed.model.FinderProfileQQMusicLoader$musicPlayEventListener$1] */
    public FinderProfileQQMusicLoader(int i16, String str, String str2, al2 al2Var) {
        super(al2Var);
        this.f101729d = i16;
        this.f101730e = str;
        this.f101731f = str2;
        this.f101732g = z6.f102632d;
        this.f101733h = w6.f102552d;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f101735m = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.model.FinderProfileQQMusicLoader$musicPlayEventListener$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ik ikVar = event.f51857g;
                Integer numValueOf = ikVar != null ? Integer.valueOf(ikVar.f213155a) : null;
                boolean z16 = true;
                if (!(((((numValueOf != null && numValueOf.intValue() == 2) || (numValueOf != null && numValueOf.intValue() == 3)) || (numValueOf != null && numValueOf.intValue() == 4)) || (numValueOf != null && numValueOf.intValue() == 7)) || (numValueOf != null && numValueOf.intValue() == 0)) && (numValueOf == null || numValueOf.intValue() != 1)) {
                    z16 = false;
                }
                if (z16) {
                    this.f101736d.getDispatcher().a();
                }
                return false;
            }
        };
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public void addRvFeed(int i16, sf2.j5 feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        if (!(feed instanceof BaseFinderFeed) || (feed instanceof sf2.t4)) {
            getDataList().add(i16, feed);
        } else {
            getDataList().add(i16, transformToMusicData(((BaseFinderFeed) feed).getFeedObject()));
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    /* renamed from: c */
    public sf2.t4 transformToMusicData(FinderItem item) {
        kotlin.jvm.internal.o.g(item, "item");
        sf2.t4 t4Var = new sf2.t4(item);
        t4Var.f355609g = 1;
        return t4Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new x6(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onAlive() {
        super.onAlive();
        alive();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onDead() {
        super.onDead();
        dead();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderProfileFeedLoader, com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        this.f101733h = getDataListJustForAdapter().size() > 0 ? w6.f102554f : w6.f102553e;
        boolean zIsInitOperation = isInitOperation(response);
        di5.q qVar = this.f101734i;
        if (qVar != null) {
            qVar.invoke(Boolean.valueOf(zIsInitOperation), Boolean.valueOf(response.getHasMore()), response.getIncrementList());
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public BaseFinderFeed transformFinderObj(FinderItem feedObj) {
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        return interceptMvFeed() ? transformToMusicData(feedObj) : super.transformFinderObj(feedObj);
    }
}
