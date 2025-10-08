package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.ix4;
import wq4.pg2;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderGroupBuyUI f96165d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FinderGroupBuyUI finderGroupBuyUI) {
        super(0);
        this.f96165d = finderGroupBuyUI;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList list;
        StringBuilder sb6 = new StringBuilder("updateViews dataList size:");
        FinderGroupBuyUI finderGroupBuyUI = this.f96165d;
        ArrayList arrayList = finderGroupBuyUI.f96105s;
        sb6.append(arrayList.size());
        sb6.append(", req size:");
        pg2 pg2Var = finderGroupBuyUI.f96104r;
        sb6.append((pg2Var == null || (list = pg2Var.getList(2)) == null) ? null : Integer.valueOf(list.size()));
        String string = sb6.toString();
        String str = finderGroupBuyUI.f96103q;
        m2.j(str, string, null);
        pg2 pg2Var2 = finderGroupBuyUI.f96104r;
        if (pg2Var2 != null) {
            LinkedList<ix4> list2 = pg2Var2.getList(2);
            kotlin.jvm.internal.o.f(list2, "getPoi_group_buy_coupon_list(...)");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list2, 10));
            for (ix4 ix4Var : list2) {
                kotlin.jvm.internal.o.d(ix4Var);
                arrayList2.add(new l22.b(ix4Var, 0, 2, null));
            }
            arrayList.addAll(arrayList2);
        }
        if (arrayList.size() <= 0) {
            m2.j(str, arrayList.size() + " maybe retry.", null);
            View viewFindViewById = finderGroupBuyUI.findViewById(R.id.dg3);
            if (viewFindViewById != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "updateData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "updateData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setOnClickListener(new k(finderGroupBuyUI));
            }
            View viewFindViewById2 = finderGroupBuyUI.findViewById(R.id.lbi);
            if (viewFindViewById2 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "updateData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "updateData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById3 = finderGroupBuyUI.findViewById(R.id.m2g);
            if (viewFindViewById3 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "updateData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "updateData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View viewFindViewById4 = finderGroupBuyUI.findViewById(R.id.dg3);
            if (viewFindViewById4 != null) {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(viewFindViewById4, arrayList6.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "updateData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "updateData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById5 = finderGroupBuyUI.findViewById(R.id.qw8);
            if (viewFindViewById5 != null) {
                ArrayList arrayList7 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList7.add(0);
                Collections.reverse(arrayList7);
                ie0.a.d(viewFindViewById5, arrayList7.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "updateData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById5.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI", "updateData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            WxRecyclerView wxRecyclerView = finderGroupBuyUI.f96107u;
            if (wxRecyclerView != null) {
                wxRecyclerView.setVisibility(0);
            }
            WxRecyclerAdapter wxRecyclerAdapter = finderGroupBuyUI.f96108v;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
        }
        return oh5.f0.f319900a;
    }
}
