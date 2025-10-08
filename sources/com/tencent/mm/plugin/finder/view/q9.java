package com.tencent.mm.plugin.finder.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class q9 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final /* synthetic */ FinderFoldedScrollLayout f124831d;

    public q9(FinderFoldedScrollLayout finderFoldedScrollLayout) {
        this.f124831d = finderFoldedScrollLayout;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int dimension = (int) view.getContext().getResources().getDimension(R.dimen.c9);
        int dimension2 = (int) view.getContext().getResources().getDimension(R.dimen.xe);
        int i16 = FinderFoldedScrollLayout.f123321p;
        this.f124831d.getClass();
        int iMax = Math.max(dimension2, 0);
        int iT0 = parent.t0(view);
        if (iT0 == 0) {
            outRect.left = dimension;
            outRect.right = iMax;
            outRect.bottom = 0;
            outRect.top = 0;
            return;
        }
        if (iT0 == r1.f123324f.size() - 1) {
            outRect.left = iMax;
            outRect.right = dimension;
            outRect.bottom = 0;
            outRect.top = 0;
            return;
        }
        outRect.left = iMax;
        outRect.right = iMax;
        outRect.bottom = 0;
        outRect.top = 0;
    }
}
