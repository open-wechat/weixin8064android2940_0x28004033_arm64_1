package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class fq extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b59;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.h4 item = (sf2.h4) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.oov);
        int i18 = item.f355387f;
        Context context = holder.f20431e;
        if (i18 == 1) {
            if (textView == null) {
                return;
            }
            textView.setText(context.getResources().getString(R.string.etz));
        } else {
            if (i18 != 2 || textView == null) {
                return;
            }
            textView.setText(context.getResources().getString(R.string.eu5));
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
