package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGroupBuyUI f96167d;

    public k(FinderGroupBuyUI finderGroupBuyUI) {
        this.f96167d = finderGroupBuyUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI$updateData$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderGroupBuyUI finderGroupBuyUI = this.f96167d;
        View viewFindViewById = finderGroupBuyUI.findViewById(R.id.lbi);
        if (viewFindViewById != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI$updateData$2$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI$updateData$2$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = finderGroupBuyUI.findViewById(R.id.m2g);
        if (viewFindViewById2 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI$updateData$2$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI$updateData$2$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById3 = finderGroupBuyUI.findViewById(R.id.qw8);
        if (viewFindViewById3 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI$updateData$2$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI$updateData$2$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int i16 = FinderGroupBuyUI.f96102w;
        finderGroupBuyUI.T6();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderGroupBuyUI$updateData$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
