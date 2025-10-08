package com.tencent.mm.plugin.finder.convert;

import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;
import wq4.qv3;

/* loaded from: classes.dex */
public final class ok extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b5s;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.b2 item = (sf2.b2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.l0g);
        qv3 qv3Var = item.f355271d;
        String str = qv3Var.f408527e;
        textView.setText(str == null || str.length() == 0 ? qv3Var.A : qv3Var.f408527e);
        holder.itemView.postDelayed(new nk(this, holder, i16), 300L);
    }
}
