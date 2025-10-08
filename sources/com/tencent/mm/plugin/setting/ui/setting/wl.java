package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class wl implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsSwitchAccountUI f152166d;

    public wl(SettingsSwitchAccountUI settingsSwitchAccountUI) {
        this.f152166d = settingsSwitchAccountUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsSwitchAccountUI settingsSwitchAccountUI = this.f152166d;
        settingsSwitchAccountUI.f151277g = false;
        settingsSwitchAccountUI.f151286s = false;
        settingsSwitchAccountUI.f151276f.setDeleteState(false);
        settingsSwitchAccountUI.f151276f.b();
        settingsSwitchAccountUI.P6();
        if (settingsSwitchAccountUI.f151276f.getAccountCount() == 0) {
            nt0.wb wbVar = nt0.wb.f314525c;
            if (((HashSet) wbVar.e()).size() > 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14978, 1, 11, wbVar.g(), wbVar.f(), vn.w0.k());
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14978, 0, 11, wbVar.g(), wbVar.f(), vn.w0.k());
            }
            Intent intentB = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.b(settingsSwitchAccountUI);
            intentB.addFlags(67108864);
            SettingsSwitchAccountUI settingsSwitchAccountUI2 = this.f152166d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentB);
            Collections.reverse(arrayList);
            ie0.a.d(settingsSwitchAccountUI2, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSwitchAccountUI$9", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            settingsSwitchAccountUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(settingsSwitchAccountUI2, "com/tencent/mm/plugin/setting/ui/setting/SettingsSwitchAccountUI$9", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            settingsSwitchAccountUI.finish();
            tw4.f.i(settingsSwitchAccountUI);
            settingsSwitchAccountUI.f151285r = false;
        }
        return false;
    }
}
