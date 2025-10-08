package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FeedUpdateEvent f97327d;

    /* renamed from: e */
    public final /* synthetic */ b f97328e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(FeedUpdateEvent feedUpdateEvent, b bVar) {
        super(0);
        this.f97327d = feedUpdateEvent;
        this.f97328e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderItem feedObject;
        FinderItem feedObject2;
        StringBuilder sb6 = new StringBuilder("feedChangeListener ");
        FeedUpdateEvent feedUpdateEvent = this.f97327d;
        sb6.append(ah0.v.t(feedUpdateEvent.f51600g.f213389a));
        sb6.append(", currentItemID:");
        b bVar = this.f97328e;
        BaseFinderFeed baseFinderFeed = bVar.f97406e;
        sb6.append((baseFinderFeed == null || (feedObject2 = baseFinderFeed.getFeedObject()) == null) ? null : ah0.v.t(feedObject2.getId()));
        sb6.append(", dataType: ");
        dl.ka kaVar = feedUpdateEvent.f51600g;
        sb6.append(kaVar.f213390b);
        com.tencent.mm.sdk.platformtools.m2.j("BaseFinderColumnCardLayoutHelper", sb6.toString(), null);
        if (kaVar.f213390b == 4 && kaVar.f213389a != 0) {
            BaseFinderFeed baseFinderFeed2 = bVar.f97406e;
            if ((baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null || feedObject.getId() != kaVar.f213389a) ? false : true) {
                bVar.b();
            }
        }
        return oh5.f0.f319900a;
    }
}
