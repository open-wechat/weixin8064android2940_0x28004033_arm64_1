package com.tencent.mm.plugin.textstatus.convert.dowhat;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.List;

/* loaded from: classes.dex */
public final class j extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.cz5;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        a64.b item = (a64.b) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.onk);
        oj.o0(textView.getPaint(), 0.8f);
        textView.setText(item.f1450d);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
