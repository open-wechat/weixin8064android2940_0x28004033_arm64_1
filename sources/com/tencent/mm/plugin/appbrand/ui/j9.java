package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class j9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b9 f84581d;

    public j9(b9 b9Var) {
        this.f84581d = b9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandUILoadingSplash$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b9 b9Var = this.f84581d;
        AppBrandRuntime appBrandRuntime = b9Var.f84346x;
        if (appBrandRuntime == null) {
            di5.a aVar = b9Var.E;
            if (aVar != null) {
                aVar.invoke();
            }
        } else if (b9Var.M) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandUILoadingSplash$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        } else {
            com.tencent.mm.plugin.appbrand.x0.g(appBrandRuntime.f70470m, com.tencent.mm.plugin.appbrand.w0.CLOSE);
            this.f84581d.f84346x.O();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandUILoadingSplash$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
