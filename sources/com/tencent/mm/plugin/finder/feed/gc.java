package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class gc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ic f100936d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f100937e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc(ic icVar, s65.q3 q3Var) {
        super(0);
        this.f100936d = icVar;
        this.f100937e = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        ic icVar = this.f100936d;
        j1 j1Var = icVar.f103192f;
        s65.q3 q3Var = this.f100937e;
        if (j1Var != null && (refreshLoadMoreLayout = j1Var.f101166n) != null) {
            refreshLoadMoreLayout.onPreFinishRefresh(q3Var);
        }
        icVar.v(q3Var);
        return oh5.f0.f319900a;
    }
}
