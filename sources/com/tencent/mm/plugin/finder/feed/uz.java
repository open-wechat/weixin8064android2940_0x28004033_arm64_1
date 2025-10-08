package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class uz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c00 f105009d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz(c00 c00Var) {
        super(0);
        this.f105009d = c00Var;
    }

    @Override // di5.a
    public Object invoke() {
        c00 c00Var = this.f105009d;
        int size = c00Var.f103191e.getDataListJustForAdapter().size();
        j1 j1Var = c00Var.f103192f;
        int iX = j1Var != null ? j1Var.j().X() : 0;
        c00Var.f103191e.getDataListJustForAdapter().clear();
        j1 j1Var2 = c00Var.f103192f;
        if (j1Var2 != null) {
            j1Var2.j().notifyItemRangeRemoved(iX, size);
        }
        j1 j1Var3 = c00Var.f103192f;
        kotlin.jvm.internal.o.e(j1Var3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderTopicFeedUIContract.TopicFeedViewCallback");
        i00 i00Var = (i00) j1Var3;
        synchronized (i00Var) {
            i00Var.Q();
        }
        c00Var.t();
        return oh5.f0.f319900a;
    }
}
