package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class s7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f81987d;

    public s7(h7 h7Var) {
        this.f81987d = h7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h7 h7Var = this.f81987d;
        com.tencent.mm.plugin.appbrand.x0.g(h7Var.getAppId(), com.tencent.mm.plugin.appbrand.w0.CLOSE);
        h7Var.F1.n();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
