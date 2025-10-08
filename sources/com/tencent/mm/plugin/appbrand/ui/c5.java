package com.tencent.mm.plugin.appbrand.ui;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class c5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandLauncherFolderUI f84390d;

    public c5(AppBrandLauncherFolderUI appBrandLauncherFolderUI) {
        this.f84390d = appBrandLauncherFolderUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        AppBrandLauncherFolderUI appBrandLauncherFolderUI = this.f84390d;
        if (appBrandLauncherFolderUI.f84134f) {
            Intent intent = new Intent(appBrandLauncherFolderUI, (Class<?>) AppBrandLauncherUI.class);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            intent.putExtra("extra_start_activity_click_timestamp_ms", System.currentTimeMillis());
            intent.putExtra("extra_enter_scene", 6);
            intent.putExtra("extra_show_recommend", false);
            intent.addFlags(67108864);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(appBrandLauncherFolderUI, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandLauncherFolderUI", "dealWidgetBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            appBrandLauncherFolderUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(appBrandLauncherFolderUI, "com/tencent/mm/plugin/appbrand/ui/AppBrandLauncherFolderUI", "dealWidgetBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            appBrandLauncherFolderUI.overridePendingTransition(com.tencent.mm.ui.nc.f196247c, com.tencent.mm.ui.nc.f196252h);
        }
        appBrandLauncherFolderUI.finish();
        return true;
    }
}
