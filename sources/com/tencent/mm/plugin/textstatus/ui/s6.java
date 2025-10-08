package com.tencent.mm.plugin.textstatus.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class s6 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f164313d;

    public s6(kotlin.jvm.internal.e0 e0Var) {
        this.f164313d = e0Var;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        float f16 = this.f164313d.f292774d;
        outRect.bottom = ((int) f16) / 2;
        outRect.left = ((int) f16) / 2;
        outRect.right = ((int) f16) / 2;
    }
}
