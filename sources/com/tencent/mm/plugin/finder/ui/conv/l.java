package com.tencent.mm.plugin.finder.ui.conv;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class l extends r {
    @Override // c75.r
    public int e() {
        return R.layout.afx;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        m item = (m) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
        TextView textView = (TextView) holder.n(R.id.ebs);
        if (textView != null) {
            textView.setText(com.tencent.mm.ui.gridviewheaders.a.e().c(new Date(item.f121362d), holder.f20431e));
        }
    }
}
