package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.yx;
import java.util.List;

/* loaded from: classes2.dex */
public final class i4 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.i;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // c75.r
    /* renamed from: n */
    public void h(c75.s0 holder, sf2.p item, int i16, int i17, boolean z16, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        if (item.f355514f == 1) {
            holder.s(R.id.jto, 8);
        } else {
            holder.s(R.id.jto, 0);
            View viewN = holder.n(R.id.jto);
            ViewGroup.LayoutParams layoutParams = viewN.getLayoutParams();
            com.tencent.mm.ui.oj.o0(((TextView) holder.n(R.id.jib)).getPaint(), 0.8f);
            int iC = yx.E1.c();
            if (layoutParams.width < iC) {
                layoutParams.width = iC;
                viewN.setLayoutParams(layoutParams);
            }
        }
        holder.n(R.id.jto).setOnClickListener(new h4(item, this, holder));
    }
}
