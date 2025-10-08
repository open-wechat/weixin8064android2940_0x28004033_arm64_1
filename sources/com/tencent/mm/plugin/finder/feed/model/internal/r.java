package com.tencent.mm.plugin.finder.feed.model.internal;

/* loaded from: classes2.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFeedLoader f102182d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f102183e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(BaseFeedLoader baseFeedLoader, n0 n0Var) {
        super(0);
        this.f102182d = baseFeedLoader;
        this.f102183e = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        BaseFeedLoader baseFeedLoader = this.f102182d;
        baseFeedLoader.a().fetchPreload(new q(baseFeedLoader, this.f102183e));
        return oh5.f0.f319900a;
    }
}
