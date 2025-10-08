package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class q6 implements DialogInterface.OnClickListener {
    public q6(SettingsAboutSystemUI settingsAboutSystemUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        p002do.a.b(!p002do.a.a());
        rg0.j1.i().r();
        com.tencent.mm.sdk.platformtools.x3.h(new p6(this));
    }
}
