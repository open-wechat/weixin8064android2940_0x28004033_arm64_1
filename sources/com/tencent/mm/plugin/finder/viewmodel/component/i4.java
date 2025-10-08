package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class i4 extends s65.u {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderAtFeedManageUIC f126611e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(FinderAtFeedManageUIC finderAtFeedManageUIC, RefreshLoadMoreLayout rlLayout) {
        super(rlLayout);
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        this.f126611e = finderAtFeedManageUIC;
    }

    @Override // s65.u
    public void a() {
        ah0.v.T(0L, new h4(this.f126611e, this));
    }
}
