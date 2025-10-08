package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class ao implements tw4.o4 {
    public ao(SettingsUI settingsUI) {
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            g4Var.b(1, R.string.git, R.raw.menu_logout_single);
            g4Var.b(2, R.string.gis, R.raw.menu_close_wechat);
        }
    }
}
