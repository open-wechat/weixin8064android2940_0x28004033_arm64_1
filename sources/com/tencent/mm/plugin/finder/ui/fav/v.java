package com.tencent.mm.plugin.finder.ui.fav;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class v extends m2 {
    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        int dimension = (int) view.getContext().getResources().getDimension(R.dimen.f36550dv);
        outRect.left = dimension;
        outRect.right = dimension;
        outRect.bottom = 0;
        if (iT0 == 0) {
            outRect.top = dimension + ((int) view.getContext().getResources().getDimension(R.dimen.f36462bl));
        } else {
            outRect.top = dimension;
        }
    }
}
