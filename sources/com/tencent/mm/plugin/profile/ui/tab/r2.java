package com.tencent.mm.plugin.profile.ui.tab;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class r2 extends androidx.recyclerview.widget.m2 {
    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        outRect.bottom = (int) view.getContext().getResources().getDimension(R.dimen.f36550dv);
        outRect.right = (int) view.getContext().getResources().getDimension(R.dimen.f36518cz);
    }
}
