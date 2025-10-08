package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class y4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandGuideUI f85116d;

    public y4(AppBrandGuideUI appBrandGuideUI) {
        this.f85116d = appBrandGuideUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AppBrandGuideUI appBrandGuideUI = this.f85116d;
        AppBrandGuideUI appBrandGuideUI2 = this.f85116d;
        Intent intentPutExtra = new Intent(appBrandGuideUI2, (Class<?>) AppBrandLauncherUI.class).putExtra("extra_enter_scene", 11);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentPutExtra);
        Collections.reverse(arrayList);
        ie0.a.d(appBrandGuideUI, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandGuideUI$3", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        appBrandGuideUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(appBrandGuideUI, "com/tencent/mm/plugin/appbrand/ui/AppBrandGuideUI$3", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ql3.f.INSTANCE.c(14750, 3, "");
        appBrandGuideUI2.finish();
    }
}
