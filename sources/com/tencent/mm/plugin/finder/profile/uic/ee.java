package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;

/* loaded from: classes2.dex */
public final class ee extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileReplayLiveUIC f116732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(FinderProfileReplayLiveUIC finderProfileReplayLiveUIC) {
        super(0);
        this.f116732d = finderProfileReplayLiveUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderRefreshLayout rlLayout = this.f116732d.getRlLayout();
        kotlin.jvm.internal.o.f(rlLayout, "access$getRlLayout(...)");
        return new com.tencent.mm.plugin.finder.view.ph(rlLayout);
    }
}
