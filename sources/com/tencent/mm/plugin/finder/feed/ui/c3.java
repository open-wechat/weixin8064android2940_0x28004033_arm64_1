package com.tencent.mm.plugin.finder.feed.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderFloatBallDetailLoader;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;

/* loaded from: classes2.dex */
public final class c3 implements com.tencent.mm.plugin.finder.feed.model.internal.q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderFloatBallDetailUI f103993a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderFloatBallDetailLoader f103994b;

    public c3(FinderFloatBallDetailUI finderFloatBallDetailUI, FinderFloatBallDetailLoader finderFloatBallDetailLoader) {
        this.f103993a = finderFloatBallDetailUI;
        this.f103994b = finderFloatBallDetailLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.q0
    public void call(int i16) {
        FinderFloatBallDetailUI finderFloatBallDetailUI = this.f103993a;
        com.tencent.mm.plugin.finder.feed.w9 w9Var = finderFloatBallDetailUI.f103415v;
        if (w9Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView = w9Var.getRecyclerView();
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
            recyclerView.post(new b3((FinderLinearLayoutManager) layoutManager, this.f103994b, finderFloatBallDetailUI, recyclerView));
        }
    }
}
