package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;

/* loaded from: classes2.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f101174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hi2.v1 f101175e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(l2 l2Var, hi2.v1 v1Var) {
        super(0);
        this.f101174d = l2Var;
        this.f101175e = v1Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        hi2.e1 e1Var = ((hi2.t1) this.f101175e).f261887a;
        kotlin.jvm.internal.o.e(e1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.newloader.CgiLoaderData<com.tencent.mm.plugin.finder.model.RVFeed>");
        l2.c(this.f101174d, (hi2.a) e1Var);
        return oh5.f0.f319900a;
    }
}
