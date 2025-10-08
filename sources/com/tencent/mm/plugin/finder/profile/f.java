package com.tencent.mm.plugin.finder.profile;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes2.dex */
public final class f extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f116416d;

    public f(h hVar) {
        this.f116416d = hVar;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iB = is4.a.b(this.f116416d.f116460a, 1) / 2;
        outRect.left = iB;
        outRect.right = iB;
        outRect.bottom = iB;
        outRect.top = iB;
    }
}
