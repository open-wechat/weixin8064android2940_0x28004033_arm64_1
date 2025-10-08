package com.tencent.mm.plugin.finder.feed.model;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class i2 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a */
    public final /* synthetic */ FinderFriendFoldedFeedLoader f102075a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(FinderFriendFoldedFeedLoader finderFriendFoldedFeedLoader) {
        super(finderFriendFoldedFeedLoader, false, 1, null);
        this.f102075a = finderFriendFoldedFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public int findMergeIndex(ArrayList srcList, List newList, int i16, Object obj) {
        kotlin.jvm.internal.o.g(srcList, "srcList");
        kotlin.jvm.internal.o.g(newList, "newList");
        return this.f102075a.getDataList().size();
    }
}
