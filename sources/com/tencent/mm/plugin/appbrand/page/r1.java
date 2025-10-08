package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class r1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w1 f81961d;

    public r1(w1 w1Var) {
        this.f81961d = w1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AppBrandRuntime runtime;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandModularizingErrorReplayView$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g3 g3Var = this.f81961d.K;
        if (g3Var != null && (runtime = g3Var.getRuntime()) != null) {
            com.tencent.mm.plugin.appbrand.x0.g(runtime.f70470m, com.tencent.mm.plugin.appbrand.w0.CLOSE);
            runtime.n();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandModularizingErrorReplayView$3$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
