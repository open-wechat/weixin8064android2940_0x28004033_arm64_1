package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class ai extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121204d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai(FinderShareFeedRelUI finderShareFeedRelUI) {
        super(1);
        this.f121204d = finderShareFeedRelUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.getPullType() != 2 && (it instanceof com.tencent.mm.plugin.finder.feed.model.z1)) {
            FinderShareFeedRelUI activity = this.f121204d;
            kotlin.jvm.internal.o.g(activity, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(sk2.u.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            com.tencent.mm.plugin.finder.feed.model.z1 z1Var = (com.tencent.mm.plugin.finder.feed.model.z1) it;
            sk2.u.G3((sk2.u) c1VarA, z1Var.f102628c, z1Var.f102626a, 0L, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
