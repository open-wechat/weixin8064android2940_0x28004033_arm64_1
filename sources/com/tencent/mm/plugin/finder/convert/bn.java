package com.tencent.mm.plugin.finder.convert;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;
import wq4.t94;

/* loaded from: classes2.dex */
public final class bn extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.dox;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        kf2.f item = (kf2.f) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.n(R.id.quw);
        t94 t94Var = item.f289107d;
        textView.setText(t94Var.f410595d);
        ((TextView) holder.n(R.id.qux)).setText(t94Var.f410596e);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        com.tencent.mm.ui.oj.o0(((TextView) holder.n(R.id.qux)).getPaint(), 0.8f);
    }
}
