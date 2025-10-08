package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.AbstractList;

/* loaded from: classes2.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileAllLayoutUIC$baseFeedLoader$1 f117213d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f117214e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderProfileAllLayoutUIC f117215f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(FinderProfileAllLayoutUIC$baseFeedLoader$1 finderProfileAllLayoutUIC$baseFeedLoader$1, BaseFinderFeed baseFinderFeed, FinderProfileAllLayoutUIC finderProfileAllLayoutUIC) {
        super(0);
        this.f117213d = finderProfileAllLayoutUIC$baseFeedLoader$1;
        this.f117214e = baseFinderFeed;
        this.f117215f = finderProfileAllLayoutUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderProfileAllLayoutUIC$baseFeedLoader$1 finderProfileAllLayoutUIC$baseFeedLoader$1 = this.f117213d;
        if (finderProfileAllLayoutUIC$baseFeedLoader$1.getDataList().size() > 0) {
            AbstractList dataList = finderProfileAllLayoutUIC$baseFeedLoader$1.getDataList();
            BaseFinderFeed baseFinderFeed = this.f117214e;
            dataList.add(1, baseFinderFeed);
            finderProfileAllLayoutUIC$baseFeedLoader$1.getDispatcher().d(1, 1);
            il ilVarJ3 = this.f117215f.J3();
            if (ilVarJ3 != null) {
                ilVarJ3.getFeedLoader().getDataList().add(0, baseFinderFeed);
                ilVarJ3.D3(true);
            }
        }
        return oh5.f0.f319900a;
    }
}
