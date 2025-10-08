package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class j5 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherUI f84577d;

    public j5(AppBrandLauncherUI appBrandLauncherUI) {
        this.f84577d = appBrandLauncherUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/AppBrandLauncherUI$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (!vs4.c.a()) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/appbrand/ui/AppBrandLauncherUI$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        AppBrandLauncherUI appBrandLauncherUI = this.f84577d;
        tw4.e1.M(appBrandLauncherUI, appBrandLauncherUI.getResources().getString(R.string.a0e), "", "", Integer.MAX_VALUE, new i5(this, appBrandLauncherUI));
        ie0.a.i(true, this, "com/tencent/mm/plugin/appbrand/ui/AppBrandLauncherUI$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
