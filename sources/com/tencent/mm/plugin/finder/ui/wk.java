package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class wk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f122229d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk(zk zkVar) {
        super(0);
        this.f122229d = zkVar;
    }

    @Override // di5.a
    public Object invoke() {
        RefreshLoadMoreLayout refreshLoadMoreLayoutL;
        com.tencent.mm.plugin.finder.feed.r0 r0Var = this.f122229d.f101373g;
        if (r0Var != null && (refreshLoadMoreLayoutL = r0Var.l()) != null) {
            refreshLoadMoreLayoutL.onChanged();
        }
        return oh5.f0.f319900a;
    }
}
