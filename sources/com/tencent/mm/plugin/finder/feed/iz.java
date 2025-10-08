package com.tencent.mm.plugin.finder.feed;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class iz extends androidx.recyclerview.widget.m2 {
    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int dimension = (int) view.getContext().getResources().getDimension(R.dimen.f37306zg);
        int dimension2 = (int) view.getContext().getResources().getDimension(R.dimen.f36506cn);
        int dimension3 = (int) view.getContext().getResources().getDimension(R.dimen.f36550dv);
        outRect.left = dimension;
        outRect.right = dimension;
        outRect.bottom = dimension3;
        outRect.top = dimension2;
    }
}
