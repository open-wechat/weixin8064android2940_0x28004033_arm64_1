package com.tencent.mm.plugin.teenmode.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherFolderUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class m5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMainMiniProgram f163170d;

    public m5(SettingsTeenModeMainMiniProgram settingsTeenModeMainMiniProgram) {
        this.f163170d = settingsTeenModeMainMiniProgram;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainMiniProgram$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.appbrand.service.e5 e5Var = (com.tencent.mm.plugin.appbrand.service.e5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.e5.class);
        Context context = this.f163170d.getContext();
        ((com.tencent.mm.plugin.appbrand.app.n2) e5Var).getClass();
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        Intent intent = new Intent();
        intent.putExtra("extra_get_usage_reason", 3);
        intent.putExtra("extra_enter_scene", 5);
        AppBrandLauncherFolderUI.f84132g.a(context, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMainMiniProgram$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
