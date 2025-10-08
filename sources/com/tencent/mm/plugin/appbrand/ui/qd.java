package com.tencent.mm.plugin.appbrand.ui;

import android.text.format.Time;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes8.dex */
public final class qd extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f84742d;

    public qd(List list) {
        this.f84742d = list;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        List list = this.f84742d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        pd holder = (pd) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        List list = this.f84742d;
        kotlin.jvm.internal.o.d(list);
        com.tencent.mm.plugin.appbrand.appstorage.k0 k0Var = (com.tencent.mm.plugin.appbrand.appstorage.k0) list.get(i16);
        if (k0Var == null) {
            return;
        }
        vu0.a.b().g(k0Var.f71844b, holder.f84703d);
        holder.f84704e.setText(k0Var.f71845c);
        holder.f84705f.setText(k0Var.f71843a);
        TextView textView = holder.f84706g;
        textView.setText(textView.getContext().getString(R.string.awl, Long.valueOf(k0Var.f71846d)));
        TextView textView2 = holder.f84707h;
        textView2.setText(textView2.getContext().getString(R.string.a5w, Long.valueOf(k0Var.f71847e)));
        TextView textView3 = holder.f84708i;
        textView3.setText(textView3.getContext().getString(R.string.f46628wo, Integer.valueOf(k0Var.f71848f)));
        TextView textView4 = holder.f84709m;
        textView4.setText(textView4.getContext().getString(R.string.awe, Long.valueOf(k0Var.f71849g)));
        Time time = new Time();
        time.set(k0Var.f71850h * 1000);
        TextView textView5 = holder.f84710n;
        textView5.setText(textView5.getContext().getString(R.string.f46627vw, qp4.s.a("yyyy.MM.dd", time).toString()));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f44195dp, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new pd(viewInflate);
    }
}
