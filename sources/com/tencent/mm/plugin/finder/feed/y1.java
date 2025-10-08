package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f105250d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(b2 b2Var) {
        super(1);
        this.f105250d = b2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b2 b2Var = this.f105250d;
        b2Var.e();
        if (((q2) b2Var).f102932t) {
            RefreshLoadMoreLayout.T(b2Var.f100461g, 0, false, null, 7, null);
        }
        return oh5.f0.f319900a;
    }
}
