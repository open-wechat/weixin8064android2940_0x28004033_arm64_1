package com.tencent.mm.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class bj extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public di5.l f186384e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f186385f = oh5.h.a(zi.f199318d);

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f186386g = oh5.h.a(yi.f199298d);

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f186387h = oh5.h.a(xi.f199200d);

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f186388i = oh5.h.a(wi.f197852d);

    @Override // c75.r
    public int e() {
        return R.layout.ect;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        com.tencent.mm.storage.o3 o3VarFa;
        vi item = (vi) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.kbq);
        r53.i3 i3Var = (r53.i3) ((oh5.n) this.f186385f).getValue();
        String str = item.f197775d;
        com.tencent.mm.storage.d3 d3VarN = (i3Var == null || (o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) i3Var).fa()) == null) ? null : o3VarFa.n(str, true);
        if (d3VarN != null) {
            p53.u0 u0Var = (p53.u0) ((oh5.n) this.f186386g).getValue();
            String strAa = u0Var != null ? ((o53.a) u0Var).aa(d3VarN) : null;
            if (strAa == null) {
                strAa = str;
            }
            if (com.tencent.mm.storage.d3.E4(str)) {
                strAa = strAa + '(' + (((ao1.e) ((oh5.n) this.f186387h).getValue()) != null ? nt0.s1.o(d3VarN.h1()) : 0) + ')';
            }
            textView.setText(strAa);
        }
        rt.b0 b0Var = (rt.b0) ((oh5.n) this.f186388i).getValue();
        if (b0Var != null) {
            View viewN = holder.n(R.id.a_4);
            kotlin.jvm.internal.o.f(viewN, "getView(...)");
            ((wf1.p) b0Var).da((ImageView) viewN, str);
        }
        LinearLayout linearLayout = (LinearLayout) holder.n(R.id.f43499u13);
        int i18 = item.f197776e;
        int i19 = item.f197777f;
        if (i19 == 1) {
            linearLayout.setBackgroundResource(R.drawable.d47);
        } else if (i18 == 0) {
            linearLayout.setBackgroundResource(R.drawable.d4_);
        } else if (i18 == i19 - 1) {
            linearLayout.setBackgroundResource(R.drawable.d48);
        } else {
            linearLayout.setBackgroundResource(R.drawable.d49);
        }
        View viewN2 = holder.n(R.id.d0v);
        if (i19 == 1 || i18 == i19 - 1) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/ui/TipUseDuplicateGroupItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/TipUseDuplicateGroupConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/ui/TipUseDuplicateGroupItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/ui/TipUseDuplicateGroupConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        holder.itemView.setOnClickListener(new aj(this, item));
    }
}
