package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class ki extends com.tencent.mm.plugin.finder.view.ph {

    /* renamed from: e */
    public final /* synthetic */ FinderProfileTingAudioUIC f117034e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki(FinderProfileTingAudioUIC finderProfileTingAudioUIC, FinderRefreshLayout rlLayout) {
        super(rlLayout);
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        this.f117034e = finderProfileTingAudioUIC;
    }

    @Override // com.tencent.mm.plugin.finder.view.ph
    public int a() {
        androidx.recyclerview.widget.c2 adapter = ((WxRecyclerView) ((oh5.n) this.f117034e.f116550n).getValue()).getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter != null) {
            return wxRecyclerAdapter.X();
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.view.ph
    public void b() {
        ah0.v.T(0L, new ji(this.f117034e, this));
    }
}
