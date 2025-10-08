package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLivePurchaseListContract;
import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;", "Lsf2/j5;", "resp", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderLivePurchaseListContract$PurchaseListPresenter$onAttach$3 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLivePurchaseListContract.PurchaseListPresenter f115825d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLivePurchaseListContract$PurchaseListPresenter$onAttach$3(FinderLivePurchaseListContract.PurchaseListPresenter purchaseListPresenter) {
        super(1);
        this.f115825d = purchaseListPresenter;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse resp = (IResponse) obj;
        o.g(resp, "resp");
        boolean hasMore = resp.getHasMore();
        FinderLivePurchaseListContract.PurchaseListPresenter purchaseListPresenter = this.f115825d;
        purchaseListPresenter.f115818g = hasMore ? 1 : 0;
        if (!resp.getHasMore()) {
            purchaseListPresenter.f().f115833d.setEnableRefresh(false);
            purchaseListPresenter.f().f115833d.setEnableLoadMore(false);
        }
        purchaseListPresenter.f().a(false);
        FinderLivePurchaseListContract.PurchaseListPresenter.c(purchaseListPresenter);
        purchaseListPresenter.e().notifyDataSetChanged();
        return f0.f319900a;
    }
}
