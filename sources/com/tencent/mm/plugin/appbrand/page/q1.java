package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class q1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w1 f81926d;

    public q1(w1 w1Var) {
        this.f81926d = w1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandModularizingErrorReplayView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f81926d.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandModularizingErrorReplayView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
