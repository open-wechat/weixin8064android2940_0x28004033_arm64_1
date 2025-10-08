package com.tencent.mm.plugin.finder.profile.uic;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class tj extends androidx.recyclerview.widget.m2 {
    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int dimension = (int) view.getContext().getResources().getDimension(R.dimen.zg);
        int dimension2 = (int) view.getContext().getResources().getDimension(R.dimen.xs);
        int dimension3 = (int) view.getContext().getResources().getDimension(R.dimen.xs);
        outRect.left = dimension;
        outRect.right = dimension;
        outRect.bottom = dimension3;
        outRect.top = dimension2;
    }
}
