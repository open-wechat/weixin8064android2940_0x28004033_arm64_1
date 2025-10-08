package com.tencent.mm.plugin.finder.presenter.contract;

import bv4.n0;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract;
import di5.p;
import dz0.qa;
import f12.a1;
import kotlin.Metadata;
import kotlin.jvm.internal.q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "firstItemPos", "lastItemPos", "Ljava/util/LinkedList;", "Lsf2/j5;", "invoke", "(II)Ljava/util/LinkedList;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderLikedFeedContract$LikedTimelinePresenter$onAttach$2 extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLikedFeedContract.LikedTimelinePresenter f115782d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLikedFeedContract$LikedTimelinePresenter$onAttach$2(FinderLikedFeedContract.LikedTimelinePresenter likedTimelinePresenter) {
        super(2);
        this.f115782d = likedTimelinePresenter;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        return ((a1) ((qa) n0.c(qa.class))).Ca(this.f115782d.f115729g, iIntValue, iIntValue2);
    }
}
