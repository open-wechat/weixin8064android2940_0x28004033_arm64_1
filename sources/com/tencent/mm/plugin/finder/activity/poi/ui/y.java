package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import s65.o3;
import wq4.o11;

/* loaded from: classes10.dex */
public final class y extends o3 {

    /* renamed from: a */
    public final /* synthetic */ FinderPoiLbsListUI f96198a;

    public y(FinderPoiLbsListUI finderPoiLbsListUI) {
        this.f96198a = finderPoiLbsListUI;
    }

    @Override // s65.o3
    public void b(int i16) {
        View f200111x;
        View f200111x2;
        m2.j("Finder.FinderPoiLbsListUI", "onLoadMoreBegin", null);
        FinderPoiLbsListUI finderPoiLbsListUI = this.f96198a;
        o11 o11Var = finderPoiLbsListUI.f96115u ? finderPoiLbsListUI.f96113s : finderPoiLbsListUI.f96111q;
        if (!(o11Var != null && o11Var.getInteger(2) == 1)) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = finderPoiLbsListUI.f96118x;
            if (refreshLoadMoreLayout == null || (f200111x = refreshLoadMoreLayout.getF200111x()) == null) {
                return;
            }
            TextView textView = (TextView) f200111x.findViewById(R.id.ili);
            if (textView != null) {
                textView.setText(R.string.el3);
            }
            TextView textView2 = (TextView) f200111x.findViewById(R.id.ili);
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            View viewFindViewById = f200111x.findViewById(R.id.ilg);
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiLbsListUI$initViews$5", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiLbsListUI$initViews$5", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        o11 o11Var2 = finderPoiLbsListUI.f96115u ? finderPoiLbsListUI.f96113s : finderPoiLbsListUI.f96111q;
        StringBuilder sb6 = new StringBuilder("checkLoadMore isSearchIng:");
        sb6.append(finderPoiLbsListUI.f96115u);
        sb6.append(" continue_flag:");
        sb6.append(o11Var2 != null ? Integer.valueOf(o11Var2.getInteger(2)) : null);
        sb6.append(" isRequest=");
        sb6.append(finderPoiLbsListUI.G);
        m2.j("Finder.FinderPoiLbsListUI", sb6.toString(), null);
        if ((o11Var2 != null && o11Var2.getInteger(2) == 1) && !finderPoiLbsListUI.G) {
            finderPoiLbsListUI.W6(finderPoiLbsListUI.D, finderPoiLbsListUI.f96115u, true);
            finderPoiLbsListUI.K = true;
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = finderPoiLbsListUI.f96118x;
        if (refreshLoadMoreLayout2 == null || (f200111x2 = refreshLoadMoreLayout2.getF200111x()) == null) {
            return;
        }
        TextView textView3 = (TextView) f200111x2.findViewById(R.id.ili);
        if (textView3 != null) {
            textView3.setText(R.string.el1);
        }
        TextView textView4 = (TextView) f200111x2.findViewById(R.id.ili);
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        View viewFindViewById2 = f200111x2.findViewById(R.id.ilg);
        if (viewFindViewById2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiLbsListUI$initViews$5", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiLbsListUI$initViews$5", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
