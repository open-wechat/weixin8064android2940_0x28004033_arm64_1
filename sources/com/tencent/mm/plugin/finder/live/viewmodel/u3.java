package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import gl.dd;

/* loaded from: classes9.dex */
public final class u3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ d4 f110984d;

    public u3(d4 d4Var) {
        this.f110984d = d4Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f110984d.f110583p.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        s3 holder = (s3) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        d4 d4Var = this.f110984d;
        Object obj = d4Var.f110583p.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        dd ddVar = (dd) obj;
        holder.itemView.setTag(Integer.valueOf(i16));
        holder.f110938d.setText(ddVar.field_notify.getString(0));
        if (d4Var.f110581n == 0) {
            d4.B3(d4Var, holder);
            View itemView = holder.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            s65.a1.h(itemView, null);
            return;
        }
        d4Var.J3(holder);
        View itemView2 = holder.itemView;
        kotlin.jvm.internal.o.f(itemView2, "itemView");
        s65.a1.h(itemView2, new t3(d4Var, ddVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        d4 d4Var = this.f110984d;
        View viewInflate = LayoutInflater.from(d4Var.getContext()).inflate(R.layout.ax7, parent, false);
        viewInflate.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        return new s3(d4Var, viewInflate);
    }
}
