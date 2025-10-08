package com.tencent.mm.plugin.finder.profile;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.search.k4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import wq4.fx4;
import wq4.qg2;
import wq4.yw4;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class z extends c2 {

    /* renamed from: d */
    public final /* synthetic */ b0 f117972d;

    public z(b0 b0Var) {
        this.f117972d = b0Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f117972d.f116395h.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        oh5.f0 f0Var;
        fx4 fx4Var;
        yw4 yw4Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (holder instanceof x) {
            b0 b0Var = this.f117972d;
            Object obj = b0Var.f116395h.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            qg2 qg2Var = (qg2) obj;
            zw5 zw5Var = (zw5) qg2Var.getCustom(0);
            if (zw5Var == null || (fx4Var = zw5Var.f416444d) == null || (yw4Var = fx4Var.f399475d) == null) {
                f0Var = null;
            } else {
                String string = qg2Var.getString(1);
                if (string == null || string.length() == 0) {
                    ((x) holder).f117966d.setText(yw4Var.f415576e);
                } else {
                    x xVar = (x) holder;
                    k4 k4Var = k4.f118307a;
                    String string2 = qg2Var.getString(1);
                    if (string2 == null) {
                        string2 = yw4Var.f415576e;
                    }
                    kotlin.jvm.internal.o.d(string2);
                    xVar.f117966d.setText(k4Var.c(string2, ""));
                }
                String string3 = qg2Var.getString(2);
                if (string3 == null || string3.length() == 0) {
                    ((x) holder).f117969g.setText(yw4Var.f415586r);
                } else {
                    x xVar2 = (x) holder;
                    k4 k4Var2 = k4.f118307a;
                    String string4 = qg2Var.getString(1);
                    if (string4 == null) {
                        string4 = yw4Var.f415586r;
                    }
                    kotlin.jvm.internal.o.d(string4);
                    xVar2.f117969g.setText(k4Var2.c(string4, ""));
                }
                x xVar3 = (x) holder;
                xVar3.f117967e.setText(yw4Var.f415590v);
                View view = xVar3.f117968f;
                int i17 = (x8.K0(yw4Var.f415590v) || x8.K0(xVar3.f117969g.getText().toString())) ? 8 : 0;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i17));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/FinderProfilePoiListView$PoiListAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/profile/FinderProfilePoiListView$PoiListAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                holder.itemView.setOnClickListener(new y(b0Var, yw4Var));
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                x xVar4 = (x) holder;
                xVar4.f117966d.setVisibility(8);
                xVar4.f117967e.setVisibility(8);
                xVar4.f117969g.setVisibility(8);
                View view2 = xVar4.f117968f;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/FinderProfilePoiListView$PoiListAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/profile/FinderProfilePoiListView$PoiListAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(this.f117972d.f116391d).inflate(R.layout.b6q, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new x(viewInflate);
    }
}
