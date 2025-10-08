package com.tencent.mm.plugin.finder.feed.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class fi extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final /* synthetic */ FinderSelfFeedLikeListUI f104267d;

    public fi(FinderSelfFeedLikeListUI finderSelfFeedLikeListUI) {
        this.f104267d = finderSelfFeedLikeListUI;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        FinderSelfFeedLikeListUI finderSelfFeedLikeListUI = this.f104267d;
        int dimension = (int) finderSelfFeedLikeListUI.getContext().getResources().getDimension(R.dimen.cn);
        int dimension2 = (int) finderSelfFeedLikeListUI.getContext().getResources().getDimension(R.dimen.cs);
        int dimension3 = (int) finderSelfFeedLikeListUI.getContext().getResources().getDimension(R.dimen.cz);
        int dimension4 = (int) finderSelfFeedLikeListUI.getContext().getResources().getDimension(R.dimen.dv);
        if (iT0 < 5) {
            outRect.top = dimension;
        } else {
            outRect.top = dimension2;
        }
        int i16 = iT0 % 5;
        if (i16 == 0) {
            outRect.left = dimension3;
            outRect.right = dimension4;
        } else if (i16 != 4) {
            outRect.left = dimension4;
            outRect.right = dimension4;
        } else {
            outRect.left = dimension4;
            outRect.right = dimension3;
        }
    }
}
