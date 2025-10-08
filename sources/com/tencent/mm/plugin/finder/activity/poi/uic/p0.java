package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f96272d;

    public p0(u0 u0Var) {
        this.f96272d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$updatePoiBasicInfo$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a aVar = this.f96272d.f96296x;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$updatePoiBasicInfo$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
