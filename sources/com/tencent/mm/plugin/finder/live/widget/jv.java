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
public final class jv extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ qv f112234d;

    public jv(qv qvVar) {
        this.f112234d = qvVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f112234d.f112964e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        ux3 ux3Var;
        nv holder = (nv) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlinx.coroutines.q2 q2Var = holder.f112644o;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        holder.f112636d.setVisibility(8);
        holder.f112637e.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = holder.f112642m.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMargins(com.tencent.mm.ui.lk.a(holder.itemView.getContext(), i16 == 0 ? 32 : 16), 0, 0, 0);
        }
        qv qvVar = this.f112234d;
        Object obj = qvVar.f112964e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        ux3 ux3Var2 = (ux3) obj;
        ov ovVar = qvVar.f112965f;
        boolean zB = kotlin.jvm.internal.o.b((ovVar == null || (ux3Var = ovVar.f112759a) == null) ? null : ux3Var.getString(0), ((ux3) qvVar.f112964e.get(i16)).getString(0));
        View view = holder.f112641i;
        int i17 = zB ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveScreenEffectWidget$ElementAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveScreenEffectWidget$ElementViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveScreenEffectWidget$ElementAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveScreenEffectWidget$ElementViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (zB) {
            qvVar.f112966g = holder;
        }
        boolean zB2 = kotlin.jvm.internal.o.b(ux3Var2.getString(0), "-1");
        TextView textView = holder.f112639g;
        ImageView imageView = holder.f112643n;
        TextView textView2 = holder.f112638f;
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
        holder.itemView.setOnClickListener(new gv(qvVar, ux3Var2, holder));
        kotlinx.coroutines.x0 x0Var = qvVar.f112961b;
        holder.f112644o = x0Var != null ? kotlinx.coroutines.l.d(x0Var, null, null, new hv(ux3Var2, holder, null), 3, null) : null;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        s65.a1.h(itemView, new iv(qvVar, ux3Var2));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.dhf, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new nv(this.f112234d, viewInflate);
    }
}
