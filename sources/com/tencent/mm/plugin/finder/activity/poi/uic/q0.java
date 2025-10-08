package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f96274d;

    public q0(u0 u0Var) {
        this.f96274d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$updatePoiBasicInfo$1$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a aVar = this.f96274d.f96298z;
        if (aVar != null) {
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$updatePoiBasicInfo$1$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
