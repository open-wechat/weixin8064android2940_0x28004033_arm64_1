package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderDishesDetailUI f96145d;

    public f(FinderDishesDetailUI finderDishesDetailUI) {
        this.f96145d = finderDishesDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI$requestFail$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderDishesDetailUI finderDishesDetailUI = this.f96145d;
        if (finderDishesDetailUI.f96098r >= finderDishesDetailUI.f96100t) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI$requestFail$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI$requestFail$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI$requestFail$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById = finderDishesDetailUI.findViewById(R.id.lbi);
        if (viewFindViewById != null) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI$requestFail$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI$requestFail$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        finderDishesDetailUI.T6();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderDishesDetailUI$requestFail$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
