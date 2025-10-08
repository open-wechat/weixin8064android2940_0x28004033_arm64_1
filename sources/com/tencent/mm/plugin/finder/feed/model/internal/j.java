package com.tencent.mm.plugin.finder.feed.model.internal;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFeedLoader f102146d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(BaseFeedLoader baseFeedLoader) {
        super(1);
        this.f102146d = baseFeedLoader;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f102146d.onFetchInitDone(it);
        return oh5.f0.f319900a;
    }
}
