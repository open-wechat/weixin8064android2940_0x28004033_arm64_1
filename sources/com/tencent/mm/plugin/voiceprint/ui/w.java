package com.tencent.mm.plugin.voiceprint.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class w implements DialogInterface.OnClickListener {
    public w(VoiceLoginUI voiceLoginUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
    }
}
