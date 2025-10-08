package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class o5 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117189b;

    public o5(FinderProfileFeedUIC finderProfileFeedUIC) {
        this.f117189b = finderProfileFeedUIC;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        androidx.recyclerview.widget.c2 adapter = this.f117189b.getRecyclerView().getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        return (i16 != 0 || (wxRecyclerAdapter != null ? wxRecyclerAdapter.X() : 0) <= 0) ? 1 : 3;
    }
}
