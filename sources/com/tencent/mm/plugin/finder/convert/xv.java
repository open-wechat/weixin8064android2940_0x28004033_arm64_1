package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes2.dex */
public final class xv extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public int f99280e = 1;

    /* renamed from: f, reason: collision with root package name */
    public int f99281f;

    @Override // c75.r
    public int e() {
        return R.layout.b_x;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c item, int i16, int i17, boolean z16, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewFindViewById = holder.itemView.findViewById(R.id.i2j);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = this.f99280e;
        layoutParams2.height = this.f99281f;
        viewFindViewById.setLayoutParams(layoutParams2);
    }
}
