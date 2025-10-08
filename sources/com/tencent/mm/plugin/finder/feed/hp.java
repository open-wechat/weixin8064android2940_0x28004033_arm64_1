package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class hp implements s65.q1 {

    /* renamed from: d */
    public final /* synthetic */ RefreshLoadMoreLayout f101079d;

    /* renamed from: e */
    public final /* synthetic */ tp f101080e;

    /* renamed from: f */
    public final /* synthetic */ gp f101081f;

    public hp(tp tpVar, gp gpVar) {
        this.f101080e = tpVar;
        this.f101081f = gpVar;
        RefreshLoadMoreLayout refreshLoadMoreLayout = tpVar.f103245g;
        if (refreshLoadMoreLayout != null) {
            this.f101079d = refreshLoadMoreLayout;
        } else {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
    }

    @Override // s65.m1
    public void onChanged() {
        this.f101079d.onChanged();
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        this.f101079d.onItemRangeChanged(i16, i17);
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        this.f101079d.onItemRangeInserted(i16, i17);
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        this.f101079d.onItemRangeMoved(i16, i17, i18);
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        tp tpVar = this.f101080e;
        RefreshLoadMoreLayout refreshLoadMoreLayout = tpVar.f103245g;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout.onItemRangeRemoved(i16, i17);
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = tpVar.f103245g;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = refreshLoadMoreLayout2.getRecyclerView().getAdapter();
        if (adapter == null || adapter.getItemCount() >= 10) {
            return;
        }
        BaseFeedLoader.requestLoadMore$default(this.f101081f.n(), false, 1, null);
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f101079d;
        refreshLoadMoreLayout.getClass();
        refreshLoadMoreLayout.O(reason);
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f101079d.onPreFinishLoadMoreSmooth(reason);
    }

    @Override // s65.p1
    public void onPreFinishRefresh(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f101079d.onPreFinishRefresh(reason);
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        this.f101079d.onItemRangeChanged(i16, i17, obj);
    }
}
