package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLikedFeedContract;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/lang/Void;", "it", "Loh5/f0;", "invoke", "(Ljava/lang/Void;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderLikedFeedContract$LikedTimelineViewCallback$initView$3 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLikedFeedContract.LikedTimelineViewCallback f115795d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLikedFeedContract$LikedTimelineViewCallback$initView$3(FinderLikedFeedContract.LikedTimelineViewCallback likedTimelineViewCallback) {
        super(1);
        this.f115795d = likedTimelineViewCallback;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        BaseFeedLoader.requestInit$default(this.f115795d.f115785e.f115729g, false, 1, null);
        return f0.f319900a;
    }
}
