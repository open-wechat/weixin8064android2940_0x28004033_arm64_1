package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import sf2.j5;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "pos", "Lsf2/j5;", "invoke", "(I)Lsf2/j5;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderLikedFeedContract$LikedTimelinePresenter$onAttach$1 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLikedFeedContract.LikedTimelinePresenter f115781d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLikedFeedContract$LikedTimelinePresenter$onAttach$1(FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter) {
        super(1);
        this.f115781d = likedTimelinePresenter;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue < 0) {
            return null;
        }
        FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter = this.f115781d;
        if (iIntValue >= likedTimelinePresenter.f115729g.getDataListJustForAdapter().size()) {
            return null;
        }
        BaseFinderFeedLoader baseFinderFeedLoader = likedTimelinePresenter.f115729g;
        j5 j5Var = baseFinderFeedLoader != null ? (j5) baseFinderFeedLoader.get(iIntValue) : null;
        if (j5Var instanceof BaseFinderFeed) {
            return (BaseFinderFeed) j5Var;
        }
        return null;
    }
}
