package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class y8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a9 f82189d;

    public y8(a9 a9Var) {
        this.f82189d = a9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandSinglePageModeFooter$doSetAppInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View.OnClickListener onClickListener = this.f82189d.f81351d;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandSinglePageModeFooter$doSetAppInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
