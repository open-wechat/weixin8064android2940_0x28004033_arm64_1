package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.CollapsibleTextView;
import java.util.List;

/* loaded from: classes2.dex */
public final class m extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.aeg;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.z item = (sf2.z) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.e_q);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        textView.setText(item.f355698d.f(context));
        com.tencent.mm.plugin.finder.view.w wVar = CollapsibleTextView.f123041x;
        View viewN = holder.n(R.id.e_q);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        wVar.a((TextView) viewN);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
