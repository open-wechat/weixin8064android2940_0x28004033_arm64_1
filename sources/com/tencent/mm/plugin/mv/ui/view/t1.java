package com.tencent.mm.plugin.mv.ui.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes7.dex */
public final class t1 extends androidx.recyclerview.widget.m2 {
    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        androidx.recyclerview.widget.c2 adapter = parent.getAdapter();
        if (iT0 < (adapter != null ? adapter.getItemCount() : -1)) {
            outRect.top = MusicMvCommentView.f142845i;
        } else {
            outRect.top = 0;
        }
    }
}
