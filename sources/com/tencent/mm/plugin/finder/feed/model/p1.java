package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f102381d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(BaseFinderFeed baseFinderFeed) {
        super(1);
        this.f102381d = baseFinderFeed;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderItem item = (FinderItem) obj;
        kotlin.jvm.internal.o.g(item, "item");
        long id6 = item.getFeedObject().getId();
        BaseFinderFeed baseFinderFeed = this.f102381d;
        boolean z16 = id6 == baseFinderFeed.getItemId();
        if (z16) {
            baseFinderFeed.getFeedObject().getFeedObject().setPermissionFlag(item.getFeedObject().getPermissionFlag());
        }
        return Boolean.valueOf(z16);
    }
}
