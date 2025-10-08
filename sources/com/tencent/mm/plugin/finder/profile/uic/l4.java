package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class l4 extends com.tencent.mm.plugin.finder.view.ph {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f117043e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(FinderProfileFeedUIC finderProfileFeedUIC, FinderRefreshLayout rlLayout) {
        super(rlLayout);
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        this.f117043e = finderProfileFeedUIC;
    }

    @Override // com.tencent.mm.plugin.finder.view.ph
    public int a() {
        androidx.recyclerview.widget.c2 adapter = this.f117043e.getRecyclerView().getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter != null) {
            return wxRecyclerAdapter.X();
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.view.ph
    public void b() {
        ah0.v.T(0L, new k4(this.f117043e, this));
    }

    @Override // com.tencent.mm.plugin.finder.view.ph, s65.p1
    public void onPreFinishRefresh(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        super.onPreFinishRefresh(reason);
    }
}
