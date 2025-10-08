package com.tencent.mm.plugin.finder.feed.model.internal;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFeedLoader f102143d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(BaseFeedLoader baseFeedLoader) {
        super(0);
        this.f102143d = baseFeedLoader;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f102143d.createDataFetch();
    }
}
