package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class s4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v4 f84973d;

    public s4(v4 v4Var) {
        this.f84973d = v4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandGameUILoadingSplash$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v4 v4Var = this.f84973d;
        if (v4Var.f85039p1) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandGameUILoadingSplash$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.plugin.appbrand.x0.g(v4Var.f85040x.f70470m, com.tencent.mm.plugin.appbrand.w0.CLOSE);
        this.f84973d.f85040x.O();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandGameUILoadingSplash$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
