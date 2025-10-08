package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class r4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAtFeedManageUIC f127607d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(FinderAtFeedManageUIC finderAtFeedManageUIC) {
        super(1);
        this.f127607d = finderAtFeedManageUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderAtFeedManageUIC finderAtFeedManageUIC = this.f127607d;
        boolean zCanScrollVertically = finderAtFeedManageUIC.E3().canScrollVertically(1);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AtFeedManageUIC", "isCallScrollDown :" + zCanScrollVertically + "  hasMore:" + it.getHasMore(), null);
        if (it.getHasMore() && !zCanScrollVertically) {
            BaseFeedLoader.requestLoadMore$default(finderAtFeedManageUIC.D3(), false, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
