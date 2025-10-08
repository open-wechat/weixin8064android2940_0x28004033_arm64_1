package com.tencent.mm.plugin.finder.convert;

import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes2.dex */
public final class mq extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b6a;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        kj2.a item = (kj2.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.e_9);
        if (textView != null) {
            textView.setText(item.f290567e);
        }
        if (textView != null) {
            textView.setOnClickListener(new kq(item));
        }
        kotlin.jvm.internal.o.d(textView);
        lq1.a.h(textView, "profile_more");
        lq1.a.a(textView, new lq(holder, item));
        lq1.a.k(textView, 40, 25496);
    }
}
