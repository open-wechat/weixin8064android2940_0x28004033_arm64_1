package com.tencent.mm.plugin.appbrand.page;

import android.content.DialogInterface;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class s1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w1 f81980d;

    public s1(w1 w1Var) {
        this.f81980d = w1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandModularizingErrorReplayView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w1 w1Var = this.f81980d;
        DialogInterface.OnClickListener positiveButton = w1Var.getPositiveButton();
        if (positiveButton != null) {
            positiveButton.onClick(w1Var, -1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandModularizingErrorReplayView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
