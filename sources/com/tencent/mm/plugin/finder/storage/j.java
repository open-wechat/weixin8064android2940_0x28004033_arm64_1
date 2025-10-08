package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class j {
    public j(kotlin.jvm.internal.i iVar) {
    }

    public final FeedData a(BaseFinderFeed baseFinderFeed) {
        kotlin.jvm.internal.o.g(baseFinderFeed, "baseFinderFeed");
        FeedData feedDataB = b(baseFinderFeed.getFeedObject());
        feedDataB.setIgnoreLongTerm(baseFinderFeed.getIgnoreLongTerm());
        feedDataB.setPositionType(baseFinderFeed.getPositionType());
        return feedDataB;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.finder.storage.FeedData b(com.tencent.mm.plugin.finder.storage.FinderItem r9) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.storage.j.b(com.tencent.mm.plugin.finder.storage.FinderItem):com.tencent.mm.plugin.finder.storage.FeedData");
    }
}
