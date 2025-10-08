package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class j4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAtFeedManageUIC f126731d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(FinderAtFeedManageUIC finderAtFeedManageUIC) {
        super(0);
        this.f126731d = finderAtFeedManageUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderAtFeedManageUIC finderAtFeedManageUIC = this.f126731d;
        RefreshLoadMoreLayout refreshLoadMoreLayoutF3 = finderAtFeedManageUIC.F3();
        kotlin.jvm.internal.o.f(refreshLoadMoreLayoutF3, "access$getRlLayout(...)");
        return new i4(finderAtFeedManageUIC, refreshLoadMoreLayoutF3);
    }
}
