package com.tencent.mm.plugin.finder.convert;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class tp extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.ain;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        com.tencent.mm.plugin.finder.feed.model.m5 item = (com.tencent.mm.plugin.finder.feed.model.m5) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.nsm);
        if (textView != null) {
            textView.setTextSize(1, 12.0f);
            textView.setText(item.getString(1));
            textView.setTextColor(holder.f20431e.getResources().getColor(R.color.BW_100_Alpha_0_6));
            textView.setBackgroundResource(R.drawable.f38430yh);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.itemView.setEnabled(true);
    }
}
