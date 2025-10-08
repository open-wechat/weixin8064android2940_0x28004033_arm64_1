package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class a00 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c00 f100365d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a00(c00 c00Var) {
        super(0);
        this.f100365d = c00Var;
    }

    @Override // di5.a
    public Object invoke() {
        j1 j1Var = this.f100365d.f103192f;
        kotlin.jvm.internal.o.e(j1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderTopicFeedUIContract.TopicFeedViewCallback");
        i00 i00Var = (i00) j1Var;
        if (i00Var.C != null) {
            WxRecyclerAdapter wxRecyclerAdapterJ = i00Var.j();
            kotlin.jvm.internal.o.d(i00Var.C);
            wxRecyclerAdapterJ.e0(r0.hashCode(), true);
        }
        return oh5.f0.f319900a;
    }
}
