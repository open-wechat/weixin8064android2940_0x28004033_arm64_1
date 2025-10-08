package com.tencent.mm.plugin.finder.lottery.history;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class f extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f113923d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(1);
        this.f113923d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        BaseFinderLotteryContract.ViewCallback viewCallback = this.f113923d.f115639f;
        RefreshLoadMoreLayout refreshLoadMoreLayoutA = viewCallback != null ? viewCallback.a() : null;
        if (refreshLoadMoreLayoutA != null) {
            refreshLoadMoreLayoutA.setEnableLoadMore(it.getHasMore());
        }
        return f0.f319900a;
    }
}
