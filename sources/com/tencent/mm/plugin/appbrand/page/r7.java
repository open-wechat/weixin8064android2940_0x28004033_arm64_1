package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class r7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f81969d;

    public r7(h7 h7Var) {
        this.f81969d = h7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h7 h7Var = this.f81969d;
        h7Var.m2(h7Var.T0(), null, null, false);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
