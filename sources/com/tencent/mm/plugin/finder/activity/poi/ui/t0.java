package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPoiNormalLbsListUI f96190d;

    public t0(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI) {
        this.f96190d = finderPoiNormalLbsListUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiNormalLbsListUI$initViews$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderPoiNormalLbsListUI finderPoiNormalLbsListUI = this.f96190d;
        l22.e eVar = finderPoiNormalLbsListUI.f96123r;
        oh5.f0 f0Var = null;
        if (eVar != null) {
            finderPoiNormalLbsListUI.e7(eVar, null, false);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            finderPoiNormalLbsListUI.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/ui/FinderPoiNormalLbsListUI$initViews$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
