package com.tencent.mm.plugin.finder.presenter.contract;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.presenter.contract.FinderBlockListContract;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import di5.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import s65.q3;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes9.dex */
final class FinderBlockListContract$BlockListViewCallback$finishLoadMore$1 extends q implements a {

    /* renamed from: d */
    public final /* synthetic */ boolean f115665d;

    /* renamed from: e */
    public final /* synthetic */ FinderBlockListContract.BlockListViewCallback f115666e;

    /* renamed from: f */
    public final /* synthetic */ List f115667f;

    /* renamed from: g */
    public final /* synthetic */ f0 f115668g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderBlockListContract$BlockListViewCallback$finishLoadMore$1(boolean z16, FinderBlockListContract.BlockListViewCallback blockListViewCallback, List list, f0 f0Var) {
        super(0);
        this.f115665d = z16;
        this.f115666e = blockListViewCallback;
        this.f115667f = list;
        this.f115668g = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f115665d;
        List list = this.f115667f;
        FinderBlockListContract.BlockListViewCallback blockListViewCallback = this.f115666e;
        if (z16) {
            blockListViewCallback.f115658d.f115653f.clear();
            blockListViewCallback.f115658d.f115653f.addAll(list);
            RefreshLoadMoreLayout refreshLoadMoreLayout = blockListViewCallback.f115662h;
            if (refreshLoadMoreLayout == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout.P(0);
            RecyclerView recyclerView = blockListViewCallback.f115661g;
            if (recyclerView == null) {
                o.o("recyclerView");
                throw null;
            }
            c2 adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        } else {
            blockListViewCallback.f115658d.f115653f.addAll(list);
            q3 q3Var = new q3(1);
            q3Var.f352594g = false;
            q3Var.f352593f = !list.isEmpty();
            q3Var.f352595h = list.size();
            RecyclerView recyclerView2 = blockListViewCallback.f115661g;
            if (recyclerView2 == null) {
                o.o("recyclerView");
                throw null;
            }
            c2 adapter2 = recyclerView2.getAdapter();
            if (adapter2 != null) {
                WxRecyclerAdapter wxRecyclerAdapter = blockListViewCallback.f115664m;
                Integer numValueOf = wxRecyclerAdapter != null ? Integer.valueOf(wxRecyclerAdapter.X() + this.f115668g.f292775d) : null;
                o.d(numValueOf);
                adapter2.notifyItemRangeInserted(numValueOf.intValue(), list.size());
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = blockListViewCallback.f115662h;
            if (refreshLoadMoreLayout2 == null) {
                o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout2.onPreFinishLoadMoreSmooth(q3Var);
        }
        blockListViewCallback.j();
        return oh5.f0.f319900a;
    }
}
