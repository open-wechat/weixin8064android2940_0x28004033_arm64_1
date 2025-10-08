package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class ni extends com.tencent.mm.plugin.finder.view.ph {

    /* renamed from: e */
    public final /* synthetic */ dj f102709e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni(dj djVar, FinderRefreshLayout finderRefreshLayout) {
        super(finderRefreshLayout);
        this.f102709e = djVar;
    }

    @Override // com.tencent.mm.plugin.finder.view.ph
    public int a() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f102709e.f100712e;
        if (wxRecyclerAdapter != null) {
            return wxRecyclerAdapter.X();
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.view.ph, s65.p1
    public void onPreFinishLoadMore(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        super.onPreFinishLoadMore(reason);
        dj djVar = this.f102709e;
        zk zkVar = djVar.f100709b;
        zkVar.getClass();
        zkVar.g().g(false);
        djVar.d();
        djVar.c(djVar.f100719l);
    }

    @Override // com.tencent.mm.plugin.finder.view.ph, s65.p1
    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        super.onPreFinishLoadMoreSmooth(reason);
        dj djVar = this.f102709e;
        zk zkVar = djVar.f100709b;
        zkVar.getClass();
        zkVar.g().g(false);
        djVar.d();
        djVar.c(djVar.f100719l);
    }
}
