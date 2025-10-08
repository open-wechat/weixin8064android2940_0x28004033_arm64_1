package com.tencent.mm.plugin.finder.convert;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import wq4.fa0;

/* loaded from: classes9.dex */
public final class x1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final String f99212d;

    /* renamed from: e */
    public final /* synthetic */ y1 f99213e;

    public x1(y1 y1Var) {
        this.f99213e = y1Var;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(rg0.j1.b().j());
        sb6.append('_');
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(System.currentTimeMillis());
        this.f99212d = sb6.toString();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f99213e.f99287g.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        s1 holder = (s1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        y1 y1Var = this.f99213e;
        Object obj = y1Var.f99287g.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        fa0 fa0Var = (fa0) obj;
        holder.f98799d.setText(fa0Var.f398916f);
        vu0.a aVarB = vu0.a.b();
        String str = fa0Var.f398915e;
        wu0.f fVar = new wu0.f();
        fVar.f417299t = true;
        aVarB.h(str, holder.f98800e, fVar.a());
        holder.itemView.setOnClickListener(new w1(fa0Var, this, y1Var));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dc0, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new s1(viewInflate);
    }
}
