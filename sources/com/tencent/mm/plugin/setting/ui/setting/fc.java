package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class fc implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsFontUI f151562d;

    public fc(SettingsFontUI settingsFontUI) {
        this.f151562d = settingsFontUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SettingsFontUI settingsFontUI = this.f151562d;
        float f16 = settingsFontUI.f150991h;
        if (settingsFontUI.f150992i != f16) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(settingsFontUI.getContext());
            r1Var.g(settingsFontUI.getContext().getResources().getString(R.string.ini));
            r1Var.a(true);
            r1Var.b(new gc(settingsFontUI, f16));
            r1Var.o();
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11609, Integer.valueOf(settingsFontUI.f150988e), Integer.valueOf(settingsFontUI.f150989f), 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsFontUI", "choose font size kvReport logID:%s , changeFontSize: %s, curFontSize:%s", 11609, Integer.valueOf(settingsFontUI.f150988e), Integer.valueOf(settingsFontUI.f150989f));
            settingsFontUI.finish();
        }
        return true;
    }
}
