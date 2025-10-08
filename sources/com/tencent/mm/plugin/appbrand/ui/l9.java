package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class l9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f84619d;

    public l9(AppBrandRuntime appBrandRuntime) {
        this.f84619d = appBrandRuntime;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandUILoadingSplashWeakNetReloadButtonContainer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandRuntime appBrandRuntime = this.f84619d;
        if (appBrandRuntime == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandUILoadingSplashWeakNetReloadButtonContainer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (appBrandRuntime instanceof ge.n) {
            ((ge.n) appBrandRuntime).X0(null, k91.b.f287804h.h());
        } else {
            appBrandRuntime.X0(null, "");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/AppBrandUILoadingSplashWeakNetReloadButtonContainer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
