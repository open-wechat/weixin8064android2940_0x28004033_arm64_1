package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class x1 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ z1 f86451d;

    public x1(z1 z1Var) {
        this.f86451d = z1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputWidgetMultiLine$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        boolean zH = this.f86451d.h();
        ie0.a.i(zH, this, "com/tencent/mm/plugin/appbrand/widget/input/AppBrandInputWidgetMultiLine$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zH;
    }
}
