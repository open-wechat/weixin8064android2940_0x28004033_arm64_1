package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class wz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c00 f105171d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz(c00 c00Var) {
        super(0);
        this.f105171d = c00Var;
    }

    @Override // di5.a
    public Object invoke() {
        c00 c00Var = this.f105171d;
        int size = c00Var.f103191e.getSize();
        j1 j1Var = c00Var.f103192f;
        int iX = j1Var != null ? j1Var.j().X() : 0;
        BaseFeedLoader baseFeedLoader = c00Var.f103191e;
        baseFeedLoader.getDataListJustForAdapter().clear();
        j1 j1Var2 = c00Var.f103192f;
        if (j1Var2 != null) {
            j1Var2.j().notifyItemRangeRemoved(iX, size);
        }
        j1 j1Var3 = c00Var.f103192f;
        kotlin.jvm.internal.o.e(j1Var3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.FinderTopicFeedUIContract.TopicFeedViewCallback");
        i00 i00Var = (i00) j1Var3;
        synchronized (i00Var) {
            if (i00Var.C != null) {
                WxRecyclerAdapter wxRecyclerAdapterJ = i00Var.j();
                kotlin.jvm.internal.o.d(i00Var.C);
                wxRecyclerAdapterJ.e0(r5.hashCode(), true);
            }
        }
        ArrayList arrayList = c00Var.f100583z.f366196e;
        if (arrayList != null) {
            baseFeedLoader.getDataListJustForAdapter().addAll(arrayList);
        }
        j1 j1Var4 = c00Var.f103192f;
        if (j1Var4 != null) {
            j1Var4.j().notifyItemRangeRemoved(iX, baseFeedLoader.getSize());
        }
        return oh5.f0.f319900a;
    }
}
