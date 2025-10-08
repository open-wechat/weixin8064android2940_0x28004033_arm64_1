package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class j1 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f107036d;

    public j1(l3 l3Var, int i16) {
        this.f107036d = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        androidx.recyclerview.widget.c2 adapter = parent.getAdapter();
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            int iT0 = parent.t0(view);
            int i16 = itemCount % 3 == 0 ? itemCount / 3 : (itemCount / 3) + 1;
            if (i16 <= 1) {
                outRect.bottom = 0;
            } else if (iT0 >= (i16 - 1) * 3) {
                outRect.bottom = 0;
            } else {
                outRect.bottom = this.f107036d;
            }
        }
    }
}
