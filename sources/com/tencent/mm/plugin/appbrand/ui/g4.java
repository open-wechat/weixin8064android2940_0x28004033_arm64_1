package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class g4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v4 f84504d;

    public g4(v4 v4Var) {
        this.f84504d = v4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandGameUILoadingSplash$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.appbrand.x0.g(this.f84504d.f85040x.f70470m, com.tencent.mm.plugin.appbrand.w0.CLOSE);
        this.f84504d.f85040x.O();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandGameUILoadingSplash$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
