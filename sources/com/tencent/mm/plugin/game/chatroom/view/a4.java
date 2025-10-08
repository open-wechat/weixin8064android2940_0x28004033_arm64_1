package com.tencent.mm.plugin.game.chatroom.view;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class a4 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f130619d;

    /* renamed from: e, reason: collision with root package name */
    public final int f130620e;

    public a4(int i16) {
        this.f130619d = i16;
        this.f130620e = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        GridLayoutManager gridLayoutManager = (GridLayoutManager) parent.getLayoutManager();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
        kotlin.jvm.internal.o.d(gridLayoutManager);
        int i16 = gridLayoutManager.f7537w;
        parent.t0(view);
        int i17 = ((GridLayoutManager.LayoutParams) layoutParams).f7541h;
        int i18 = i16 - 1;
        int i19 = this.f130619d * i18;
        int i26 = this.f130620e;
        int i27 = (i19 + (i26 * 2)) / i16;
        int i28 = ((i17 * ((i27 - i26) - i26)) / i18) + i26;
        outRect.set(i28, 0, i27 - i28, 0);
    }
}
