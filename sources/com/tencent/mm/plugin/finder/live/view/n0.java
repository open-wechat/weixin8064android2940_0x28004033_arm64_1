package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.lk;

/* loaded from: classes.dex */
public final class n0 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final Context f110138d;

    /* renamed from: e */
    public final int f110139e;

    public n0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f110138d = context;
        this.f110139e = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 12);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view) % 2;
        outRect.bottom = this.f110139e;
    }
}
