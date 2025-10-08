package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class m6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f81775d;

    public m6(p5 p5Var) {
        this.f81775d = p5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandPageView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p5 p5Var = this.f81775d;
        com.tencent.mm.plugin.appbrand.x0.g(p5Var.getAppId(), com.tencent.mm.plugin.appbrand.w0.CLOSE);
        AppBrandRuntime appBrandRuntime = (AppBrandRuntime) p5Var.C.get();
        if (appBrandRuntime != null) {
            appBrandRuntime.n();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
