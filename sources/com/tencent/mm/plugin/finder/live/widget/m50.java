package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.hl4;
import wq4.rv1;

/* loaded from: classes.dex */
public final class m50 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ Context f112484d;

    /* renamed from: e */
    public final /* synthetic */ o50 f112485e;

    public m50(Context context, o50 o50Var) {
        this.f112484d = context;
        this.f112485e = o50Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((LinkedList) ((oh5.n) this.f112485e.I).getValue()).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        h50 holder = (h50) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        o50 o50Var = this.f112485e;
        Object obj = ((LinkedList) ((oh5.n) o50Var.I).getValue()).get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        i50 i50Var = (i50) obj;
        TextView textView = holder.f111960e;
        textView.setText(i50Var.f112058b);
        TextView textView2 = holder.f111961f;
        textView2.setText(i50Var.f112059c);
        View view = holder.f111962g;
        hl4 hl4Var = o50Var.f112685J;
        hl4 hl4Var2 = i50Var.f112057a;
        int i17 = hl4Var2 == hl4Var ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/LiveNoticeSendTypePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/LiveNoticeSendTypePanel$SendTypeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/LiveNoticeSendTypePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/LiveNoticeSendTypePanel$SendTypeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        l50 l50Var = new l50(o50Var, i50Var, this);
        View view2 = holder.f111959d;
        view2.setOnClickListener(l50Var);
        hl4 hl4Var3 = hl4.Manual;
        Context context = this.f112484d;
        if (hl4Var2 == hl4Var3) {
            rv1 rv1Var = o50Var.K;
            if ((rv1Var == null || md2.k4.f304092a.f2(rv1Var)) ? false : true) {
                View view3 = holder.f111962g;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/LiveNoticeSendTypePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/LiveNoticeSendTypePanel$SendTypeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/LiveNoticeSendTypePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/LiveNoticeSendTypePanel$SendTypeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setOnClickListener(null);
                textView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_2));
                textView2.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_2));
                return;
            }
        }
        textView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_9));
        textView2.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_3));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f112484d).inflate(R.layout.do7, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new h50(viewInflate);
    }
}
