package com.tencent.mm.plugin.finder.feed.model.internal;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFeedLoader f102177d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(BaseFeedLoader baseFeedLoader) {
        super(0);
        this.f102177d = baseFeedLoader;
    }

    @Override // di5.a
    public Object invoke() {
        BaseFeedLoader baseFeedLoader = this.f102177d;
        baseFeedLoader.a().fetchInit(baseFeedLoader);
        return oh5.f0.f319900a;
    }
}
