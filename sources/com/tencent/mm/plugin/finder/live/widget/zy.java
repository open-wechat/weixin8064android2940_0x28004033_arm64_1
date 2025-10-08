package com.tencent.mm.plugin.finder.live.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes3.dex */
public final class zy extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final int f113839d;

    public zy(FinderLiveVisitorActiveDetailWidget finderLiveVisitorActiveDetailWidget, int i16) {
        this.f113839d = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        outRect.bottom = this.f113839d;
    }
}
