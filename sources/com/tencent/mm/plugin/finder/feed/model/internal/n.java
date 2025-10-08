package com.tencent.mm.plugin.finder.feed.model.internal;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFeedLoader f102174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f102175e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f102176f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(BaseFeedLoader baseFeedLoader, Object obj, n0 n0Var) {
        super(1);
        this.f102174d = baseFeedLoader;
        this.f102175e = obj;
        this.f102176f = n0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse iResponse = (IResponse) obj;
        oh5.f0 f0Var = oh5.f0.f319900a;
        BaseFeedLoader baseFeedLoader = this.f102174d;
        oh5.f0 f0Var2 = null;
        if (iResponse != null) {
            m2.j(baseFeedLoader.getF113903f(), "request hit cache", null);
            baseFeedLoader.onFetchDone(iResponse);
            f0Var2 = f0Var;
        }
        if (f0Var2 == null) {
            p0.fetch$default(baseFeedLoader.a(), this.f102175e, this.f102176f, false, 4, null);
        }
        return f0Var;
    }
}
