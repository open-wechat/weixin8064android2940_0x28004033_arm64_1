package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class vl implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsSwitchAccountUI f152138d;

    public vl(SettingsSwitchAccountUI settingsSwitchAccountUI) {
        this.f152138d = settingsSwitchAccountUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsSwitchAccountUI settingsSwitchAccountUI = this.f152138d;
        if (!settingsSwitchAccountUI.f151277g) {
            settingsSwitchAccountUI.f151277g = true;
            settingsSwitchAccountUI.f151276f.setDeleteState(true);
            settingsSwitchAccountUI.f151276f.b();
            settingsSwitchAccountUI.P6();
            nt0.wb wbVar = nt0.wb.f314525c;
            if (((HashSet) wbVar.e()).size() > 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14978, 1, 3, wbVar.g(), wbVar.f(), vn.w0.k());
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14978, 0, 3, wbVar.g(), wbVar.f(), vn.w0.k());
            }
        }
        return false;
    }
}
