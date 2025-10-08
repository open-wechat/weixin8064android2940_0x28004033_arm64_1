package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class e6 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f104204d;

    public e6(Context context, int i16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? (int) context.getResources().getDimension(R.dimen.f36462bl) : i16;
        kotlin.jvm.internal.o.g(context, "context");
        this.f104204d = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int i16 = this.f104204d;
        outRect.left = i16;
        outRect.right = i16;
        outRect.bottom = i16;
        outRect.top = i16;
    }
}
