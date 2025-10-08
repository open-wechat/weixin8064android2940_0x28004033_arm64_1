package com.tencent.mm.plugin.finder.feed.model.internal;

/* loaded from: classes2.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFeedLoader f102150d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IResponse f102151e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(BaseFeedLoader baseFeedLoader, IResponse iResponse) {
        super(1);
        this.f102150d = baseFeedLoader;
        this.f102151e = iResponse;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f102150d.onFetchInsertedDone(this.f102151e);
        return oh5.f0.f319900a;
    }
}
