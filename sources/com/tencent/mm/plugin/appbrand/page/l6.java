package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class l6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p5 f81736d;

    public l6(p5 p5Var) {
        this.f81736d = p5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandPageView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p5 p5Var = this.f81736d;
        AppBrandRuntime appBrandRuntime = (AppBrandRuntime) p5Var.C.get();
        if (!p5Var.o1() && appBrandRuntime != null) {
            appBrandRuntime.d0().y(p5Var.W, "scene_actionbar_back");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageView$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
