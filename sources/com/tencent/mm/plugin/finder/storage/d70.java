package com.tencent.mm.plugin.finder.storage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class d70 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f119522d = is4.a.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 1.0f);

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        GridLayoutManager gridLayoutManager = (GridLayoutManager) parent.getLayoutManager();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
        GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) layoutParams;
        int iT0 = parent.t0(view);
        kotlin.jvm.internal.o.d(gridLayoutManager);
        int i16 = gridLayoutManager.f7537w;
        int iA = gridLayoutManager.B.a(iT0, i16);
        int i17 = this.f119522d;
        if (iA == 0) {
            outRect.top = i17;
        }
        outRect.bottom = i17;
        if (layoutParams2.f7542i == i16) {
            outRect.left = i17;
            outRect.right = i17;
            return;
        }
        float f16 = i16 - layoutParams2.f7541h;
        float f17 = i16;
        int i18 = (int) ((f16 / f17) * i17);
        outRect.left = i18;
        outRect.right = (int) ((((i17 * 1.0f) * (i16 + 1)) / f17) - i18);
    }
}
