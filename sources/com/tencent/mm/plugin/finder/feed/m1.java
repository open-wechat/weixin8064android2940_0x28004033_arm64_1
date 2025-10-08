package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hi2.z1 f101479d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(hi2.z1 z1Var) {
        super(1);
        this.f101479d = z1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        hi2.v1 state = (hi2.v1) obj;
        kotlin.jvm.internal.o.g(state, "state");
        hi2.z1 z1Var = this.f101479d;
        z1Var.getClass();
        boolean z16 = state instanceof hi2.u1;
        RefreshLoadMoreLayout refreshLoadMoreLayout = z1Var.f261919d;
        if (z16) {
            refreshLoadMoreLayout.onPreFinishRefresh(((hi2.u1) state).f261891a.a());
        } else if (state instanceof hi2.t1) {
            if (z1Var.f261920e) {
                refreshLoadMoreLayout.onPreFinishLoadMoreSmooth(((hi2.t1) state).f261887a.a());
            } else {
                refreshLoadMoreLayout.onPreFinishLoadMore(((hi2.t1) state).f261887a.a());
            }
        }
        return oh5.f0.f319900a;
    }
}
