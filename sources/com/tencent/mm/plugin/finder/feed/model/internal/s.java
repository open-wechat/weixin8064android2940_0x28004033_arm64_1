package com.tencent.mm.plugin.finder.feed.model.internal;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFeedLoader f102184d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(BaseFeedLoader baseFeedLoader) {
        super(1);
        this.f102184d = baseFeedLoader;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse iResponse = (IResponse) obj;
        oh5.f0 f0Var = oh5.f0.f319900a;
        BaseFeedLoader baseFeedLoader = this.f102184d;
        oh5.f0 f0Var2 = null;
        if (iResponse != null) {
            m2.j(baseFeedLoader.getF113903f(), "requestRefresh hit cache", null);
            baseFeedLoader.onFetchDone(iResponse);
            f0Var2 = f0Var;
        }
        if (f0Var2 == null) {
            baseFeedLoader.a().fetchRefresh(baseFeedLoader);
        }
        return f0Var;
    }
}
