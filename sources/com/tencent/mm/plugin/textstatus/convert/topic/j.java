package com.tencent.mm.plugin.textstatus.convert.topic;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes7.dex */
public final class j extends m2 {

    /* renamed from: d */
    public final int f163392d;

    public j(int i16) {
        this.f163392d = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        int i16 = ((GridLayoutManager) layoutManager).f7537w;
        int i17 = iT0 % i16;
        int i18 = i16 - 1;
        int i19 = this.f163392d;
        if (i17 == i18) {
            outRect.left = i19 / 2;
        } else {
            outRect.right = i19 / 2;
        }
    }
}
