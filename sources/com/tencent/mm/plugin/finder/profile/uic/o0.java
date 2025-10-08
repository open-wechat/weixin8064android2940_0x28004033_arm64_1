package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileAllLayoutUIC f117183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderProfileAllLayoutUIC$baseFeedLoader$1 f117184e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(FinderProfileAllLayoutUIC finderProfileAllLayoutUIC, FinderProfileAllLayoutUIC$baseFeedLoader$1 finderProfileAllLayoutUIC$baseFeedLoader$1) {
        super(0);
        this.f117183d = finderProfileAllLayoutUIC;
        this.f117184e = finderProfileAllLayoutUIC$baseFeedLoader$1;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f117183d.f116497h - 1;
        FinderProfileAllLayoutUIC$baseFeedLoader$1 finderProfileAllLayoutUIC$baseFeedLoader$1 = this.f117184e;
        if (i16 < finderProfileAllLayoutUIC$baseFeedLoader$1.getDataList().size() && i16 >= 0) {
            finderProfileAllLayoutUIC$baseFeedLoader$1.getDataList().remove(i16);
            finderProfileAllLayoutUIC$baseFeedLoader$1.getDispatcher().e(i16, 1);
        }
        return oh5.f0.f319900a;
    }
}
