package com.tencent.mm.plugin.finder.feed.model.internal;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFeedLoader f102152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IResponse f102153e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(BaseFeedLoader baseFeedLoader, IResponse iResponse) {
        super(1);
        this.f102152d = baseFeedLoader;
        this.f102153e = iResponse;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f102152d.onFetchLoadMoreDone(this.f102153e);
        return oh5.f0.f319900a;
    }
}
