package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class o7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p7 f81849d;

    public o7(p7 p7Var) {
        this.f81849d = p7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$15$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "CustomRightButton click", null);
        h7 h7Var = this.f81849d.f81893a;
        com.tencent.mm.sdk.platformtools.m2.j("OnCustomRightButtonClickEvent", "OnCustomRightButtonClickEvent dispatch", null);
        fb1.f fVar = new fb1.f();
        fVar.u(h7Var.c1());
        fVar.m();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$15$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
