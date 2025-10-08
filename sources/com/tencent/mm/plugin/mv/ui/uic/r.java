package com.tencent.mm.plugin.mv.ui.uic;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes4.dex */
public final class r extends androidx.recyclerview.widget.m2 {
    public r(c0 c0Var) {
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 6);
        outRect.set(iB, 0, iB, 0);
    }
}
