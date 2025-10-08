package com.tencent.mm.plugin.finder.lottery.history;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;
import qp4.m1;
import sf2.x2;
import wq4.x05;

/* loaded from: classes.dex */
public final class p extends r {
    @Override // c75.r
    public int e() {
        return R.layout.ayx;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        x2 item = (x2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        holder.f20435i = item;
        Context context = holder.f20431e;
        context.getResources();
        TextView textView = (TextView) holder.n(R.id.isc);
        x05 x05Var = item.f355651d;
        textView.setText(x05Var.getString(2));
        ((TextView) holder.n(R.id.o7z)).setText(m1.g(context.getString(R.string.ejq), x05Var.getLong(1) * 1000));
        ((TextView) holder.n(R.id.isj)).setText(x05Var.getString(3));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
