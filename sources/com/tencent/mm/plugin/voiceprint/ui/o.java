package com.tencent.mm.plugin.voiceprint.ui;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class o implements DialogInterface.OnClickListener {
    public o(SettingsVoicePrintUI settingsVoicePrintUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
    }
}
