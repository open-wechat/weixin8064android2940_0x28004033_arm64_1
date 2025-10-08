package com.tencent.mm.plugin.finder.feed;

import android.view.ViewGroup;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class ot extends WxRecyclerAdapter {
    public ot(ArrayList arrayList, c75.s sVar) {
        super(sVar, arrayList, false);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, androidx.recyclerview.widget.c2
    /* renamed from: x0 */
    public void onViewAttachedToWindow(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            return;
        }
        ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = holder.getItemViewType() == -1 || holder.getItemViewType() == 2003;
    }
}
