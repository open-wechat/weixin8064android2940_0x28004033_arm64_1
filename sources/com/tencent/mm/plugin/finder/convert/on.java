package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class on extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.ah7;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        com.tencent.mm.plugin.finder.feed.ql item = (com.tencent.mm.plugin.finder.feed.ql) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        holder.q(R.id.gzb, item.f102992f);
        ViewGroup.LayoutParams layoutParams = holder.n(R.id.gzc).getLayoutParams();
        int integer = item.f102990d.getInteger(2);
        Context context = holder.f20431e;
        if (integer == 0) {
            layoutParams.height = (int) context.getResources().getDimension(R.dimen.f37244xm);
        } else {
            layoutParams.height = (int) context.getResources().getDimension(R.dimen.f36526d7);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.n(R.id.gzb);
        if (textView == null) {
            return;
        }
        textView.setText("");
    }
}
