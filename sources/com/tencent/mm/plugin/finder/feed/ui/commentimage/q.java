package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.ui.i6;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentImageFlowUI f104127d;

    /* renamed from: e */
    public final /* synthetic */ LoadMoreFooter f104128e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(FinderCommentImageFlowUI finderCommentImageFlowUI, LoadMoreFooter loadMoreFooter) {
        super(0);
        this.f104127d = finderCommentImageFlowUI;
        this.f104128e = loadMoreFooter;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView.LayoutManager layoutManager;
        i6 i6Var;
        View viewF;
        int[] iArrC;
        int i16;
        RecyclerView recyclerView;
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104127d;
        RecyclerView recyclerView2 = finderCommentImageFlowUI.f104024r;
        if (recyclerView2 != null && (layoutManager = recyclerView2.getLayoutManager()) != null && (viewF = (i6Var = finderCommentImageFlowUI.f104026t).f(layoutManager)) != null && (((i16 = (iArrC = i6Var.c(layoutManager, viewF))[0]) != 0 || iArrC[1] != 0) && (recyclerView = finderCommentImageFlowUI.f104024r) != null)) {
            recyclerView.smoothScrollBy(i16, iArrC[1]);
        }
        LoadMoreFooter loadMoreFooter = this.f104128e;
        if (loadMoreFooter != null) {
            loadMoreFooter.setOnRefreshStateNone(null);
        }
        return oh5.f0.f319900a;
    }
}
