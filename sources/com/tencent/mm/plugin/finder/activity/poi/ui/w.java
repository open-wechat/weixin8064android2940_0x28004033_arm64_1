package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPoiLbsListUI f96194d;

    public w(FinderPoiLbsListUI finderPoiLbsListUI) {
        this.f96194d = finderPoiLbsListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiLbsListUI$initViews$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderPoiLbsListUI finderPoiLbsListUI = this.f96194d;
        l22.e eVar = finderPoiLbsListUI.f96116v;
        oh5.f0 f0Var = null;
        if (eVar != null) {
            finderPoiLbsListUI.V6(eVar, null, false);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            finderPoiLbsListUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiLbsListUI$initViews$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
