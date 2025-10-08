package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class z7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f82211d;

    public z7(h7 h7Var) {
        this.f82211d = h7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h7 h7Var = this.f82211d;
        com.tencent.mm.plugin.appbrand.report.s0.e(h7Var.getAppId(), h7Var.e1(), 22, "", com.tencent.mm.sdk.platformtools.x8.i1(), 1, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
