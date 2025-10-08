package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class z0 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiListLoader f102625a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(FinderEmojiListLoader finderEmojiListLoader) {
        super(finderEmojiListLoader, false, 1, null);
        this.f102625a = finderEmojiListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        s65.q3 q3Var = new s65.q3(0);
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = new com.tencent.mm.plugin.finder.feed.model.internal.b1(response.getHasMore() ? 2 : 7, response.getIncrementList(), false, null, 12, null);
        FinderEmojiListLoader finderEmojiListLoader = this.f102625a;
        finderEmojiListLoader.checkIsNeedUiThread(true, new y0(this, b1Var, q3Var, lVar, response, finderEmojiListLoader));
    }
}
