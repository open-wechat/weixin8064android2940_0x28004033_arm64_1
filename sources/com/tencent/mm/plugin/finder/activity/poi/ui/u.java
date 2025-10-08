package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPoiLbsListUI f96191d;

    public u(FinderPoiLbsListUI finderPoiLbsListUI) {
        this.f96191d = finderPoiLbsListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiLbsListUI$initViews$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f96191d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiLbsListUI$initViews$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
