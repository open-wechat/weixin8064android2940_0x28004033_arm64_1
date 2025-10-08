package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ux3;

/* loaded from: classes9.dex */
public final class bd extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ id f111335d;

    public bd(id idVar) {
        this.f111335d = idVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f111335d.f112083e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        ux3 ux3Var;
        fd holder = (fd) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlinx.coroutines.q2 q2Var = holder.f111803o;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        holder.f111795d.setVisibility(8);
        holder.f111796e.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = holder.f111801m.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMargins(com.tencent.mm.ui.lk.a(holder.itemView.getContext(), i16 == 0 ? 32 : 16), 0, 0, 0);
        }
        id idVar = this.f111335d;
        Object obj = idVar.f112083e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        ux3 ux3Var2 = (ux3) obj;
        gd gdVar = idVar.f112084f;
        boolean zB = kotlin.jvm.internal.o.b((gdVar == null || (ux3Var = gdVar.f111892a) == null) ? null : ux3Var.getString(0), ((ux3) idVar.f112083e.get(i16)).getString(0));
        View view = holder.f111800i;
        int i17 = zB ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveElementWidget$ElementAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveElementWidget$ElementViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveElementWidget$ElementAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveElementWidget$ElementViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (zB) {
            idVar.f112085g = holder;
        }
        boolean zB2 = kotlin.jvm.internal.o.b(ux3Var2.getString(0), "-1");
        TextView textView = holder.f111798g;
        ImageView imageView = holder.f111802n;
        TextView textView2 = holder.f111797f;
        if (zB2) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            imageView.setVisibility(8);
        } else {
            textView.setVisibility(8);
            textView2.setVisibility(0);
            textView2.setText(ux3Var2.getString(1));
            imageView.setVisibility(0);
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.e().c(new oe2.z3(ux3Var2.getString(2), com.tencent.mm.plugin.finder.storage.f40.f119621e), imageView, p1Var.h(oe2.o1.C));
        }
        holder.itemView.setOnClickListener(new yc(idVar, ux3Var2, holder));
        kotlinx.coroutines.x0 x0Var = idVar.f112080b;
        holder.f111803o = x0Var != null ? kotlinx.coroutines.l.d(x0Var, null, null, new zc(ux3Var2, holder, null), 3, null) : null;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        s65.a1.h(itemView, new ad(idVar, ux3Var2));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.aoy, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new fd(this.f111335d, viewInflate);
    }
}
