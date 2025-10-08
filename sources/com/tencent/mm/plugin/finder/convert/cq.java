package com.tencent.mm.plugin.finder.convert;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes2.dex */
public final class cq extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.f45123b55;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.j5 item = (sf2.j5) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
            ((TextView) holder.n(R.id.k5h)).setText(((sf2.i4) item).f355404d);
        }
    }
}
