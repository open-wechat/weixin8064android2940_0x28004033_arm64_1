package com.tencent.mm.plugin.finder.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class pi extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final /* synthetic */ FinderSnsHeaderView f124803d;

    public pi(FinderSnsHeaderView finderSnsHeaderView) {
        this.f124803d = finderSnsHeaderView;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int dimension = (int) view.getContext().getResources().getDimension(R.dimen.c9);
        int dimension2 = (int) view.getContext().getResources().getDimension(R.dimen.xe);
        int iT0 = parent.t0(view);
        androidx.recyclerview.widget.c2 adapter = this.f124803d.getRecyclerView().getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        if (iT0 == 0) {
            outRect.left = dimension;
            outRect.right = dimension2;
            outRect.bottom = 0;
            outRect.top = 0;
            return;
        }
        if (iT0 == itemCount - 1) {
            outRect.left = dimension2;
            outRect.right = dimension;
            outRect.bottom = 0;
            outRect.top = 0;
            return;
        }
        outRect.left = dimension2;
        outRect.right = dimension2;
        outRect.bottom = 0;
        outRect.top = 0;
    }
}
