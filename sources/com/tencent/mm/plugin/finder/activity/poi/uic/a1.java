package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f96210d;

    public a1(b1 b1Var) {
        this.f96210d = b1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiRecommendDishesUIC$updatePoiBasicInfo$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f96210d.C3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiRecommendDishesUIC$updatePoiBasicInfo$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
