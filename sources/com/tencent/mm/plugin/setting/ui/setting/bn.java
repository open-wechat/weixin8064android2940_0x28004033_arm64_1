package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class bn implements DialogInterface.OnClickListener {
    public bn(SettingsUI settingsUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11545, 5);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsUI", "reprot: MM_LightPushCloseWechat == OP_CloseCancel", null);
    }
}
