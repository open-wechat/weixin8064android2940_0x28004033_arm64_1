package com.tencent.mm.plugin.finder.feed.model.internal;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFeedLoader f102178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f102179e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(BaseFeedLoader baseFeedLoader, boolean z16) {
        super(1);
        this.f102178d = baseFeedLoader;
        this.f102179e = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse iResponse = (IResponse) obj;
        oh5.f0 f0Var = oh5.f0.f319900a;
        BaseFeedLoader baseFeedLoader = this.f102178d;
        oh5.f0 f0Var2 = null;
        if (iResponse != null) {
            m2.j(baseFeedLoader.getF113903f(), "requestLoadMore hit cache", null);
            baseFeedLoader.onFetchDone(iResponse);
            f0Var2 = f0Var;
        }
        if (f0Var2 == null) {
            baseFeedLoader.a().fetchLoadMore(baseFeedLoader, this.f102179e);
        }
        return f0Var;
    }
}
