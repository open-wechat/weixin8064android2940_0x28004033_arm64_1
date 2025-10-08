package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.sj;
import dz0.p7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.h91;
import wq4.i91;
import wq4.z81;

/* loaded from: classes2.dex */
public final class v extends c75.r {

    /* renamed from: e */
    public final String f115030e;

    /* renamed from: f */
    public final int f115031f;

    /* renamed from: g */
    public final String f115032g;

    public v(String themeId, int i16) {
        kotlin.jvm.internal.o.g(themeId, "themeId");
        this.f115030e = themeId;
        this.f115031f = i16;
        this.f115032g = "AggregationCardProductItemConvert";
    }

    @Override // c75.r
    public int e() {
        return R.layout.dvk;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ug2.g item = (ug2.g) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        z81 z81Var = item.f372848e;
        View viewFindViewById = holder.itemView.findViewById(R.id.qnr);
        View viewFindViewById2 = holder.itemView.findViewById(R.id.qns);
        View viewFindViewById3 = holder.itemView.findViewById(R.id.qnt);
        View viewFindViewById4 = holder.itemView.findViewById(R.id.s19);
        kotlin.jvm.internal.o.d(viewFindViewById);
        i91 i91Var = item.f372847d;
        n(viewFindViewById, i91Var, 0);
        kotlin.jvm.internal.o.d(viewFindViewById2);
        n(viewFindViewById2, i91Var, 1);
        kotlin.jvm.internal.o.d(viewFindViewById3);
        n(viewFindViewById3, i91Var, 2);
        kotlin.jvm.internal.o.d(viewFindViewById4);
        n(viewFindViewById4, i91Var, 3);
        holder.itemView.setOnClickListener(new u(this, z81Var, i91Var, holder, item));
    }

    public final void n(View view, i91 i91Var, int i16) {
        int iA = (this.f115031f - is4.a.a(view.getContext(), 40.0f)) / 2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = iA;
        layoutParams.height = iA;
        LinkedList product_item = i91Var.f401417f;
        kotlin.jvm.internal.o.f(product_item, "product_item");
        h91 h91Var = (h91) ph5.n0.Y(product_item, i16);
        StringBuilder sb6 = new StringBuilder("bind product ");
        sb6.append(h91Var != null ? h91Var.f400623e : null);
        sb6.append(" at index ");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j(this.f115032g, sb6.toString(), null);
        ImageView imageView = (ImageView) view.findViewById(R.id.l74);
        TextView textView = (TextView) view.findViewById(R.id.l7g);
        kotlin.jvm.internal.o.d(textView);
        sj.a(textView);
        if (h91Var == null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardProductItemConvert", "bindProductItemV2", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveAggregationCardProductGroup;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardProductItemConvert", "bindProductItemV2", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveAggregationCardProductGroup;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardProductItemConvert", "bindProductItemV2", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveAggregationCardProductGroup;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/AggregationCardProductItemConvert", "bindProductItemV2", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/FinderLiveAggregationCardProductGroup;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
        v52.d5 d5Var = (v52.d5) bv4.n0.c(v52.d5.class);
        String str = h91Var.f400622d;
        if (str == null) {
            str = "";
        }
        gj0.c cVarA = m1Var.a(((p7) d5Var).aa(str, f40.f119622f));
        kotlin.jvm.internal.o.d(imageView);
        cVarA.c(imageView);
        textView.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eef, ((p7) ((v52.d5) bv4.n0.c(v52.d5.class))).sa(h91Var.f400625g)));
    }
}
