package com.tencent.mm.plugin.teenmode.ui;

import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class r2 extends c75.r {
    public r2(w2 w2Var) {
    }

    @Override // c75.r
    public int e() {
        return R.layout.cm6;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        p2 item = (p2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ((TextView) holder.n(R.id.nzp)).setText(item.f163195d.getString(1));
        TextView textView = (TextView) holder.n(R.id.nzp);
        if (textView != null) {
            textView.setTextColor(holder.f20431e.getResources().getColor(item.f163196e ? R.color.Brand_100 : R.color.FG_0));
        }
        holder.n(R.id.nzo).setBackgroundResource(item.f163196e ? R.drawable.f38385xb : R.drawable.f38384xa);
    }
}
