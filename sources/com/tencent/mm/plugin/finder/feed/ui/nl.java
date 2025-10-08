package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.feed.g10;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class nl extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTopicTimelineUI f104573d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl(FinderTopicTimelineUI finderTopicTimelineUI) {
        super(1);
        this.f104573d = finderTopicTimelineUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderTopicTimelineUI finderTopicTimelineUI = this.f104573d;
        g10 g10Var = finderTopicTimelineUI.B;
        if (g10Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        g10Var.l().setRefreshingState(false);
        g10 g10Var2 = finderTopicTimelineUI.B;
        if (g10Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        g10Var2.l().t(new ll(it, finderTopicTimelineUI));
        g10 g10Var3 = finderTopicTimelineUI.B;
        if (g10Var3 != null) {
            g10Var3.getRecyclerView().post(new ml(finderTopicTimelineUI));
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }
}
