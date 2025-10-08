package com.tencent.mm.plugin.voiceprint.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public class n implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsVoicePrintUI f166208d;

    public n(SettingsVoicePrintUI settingsVoicePrintUI) {
        this.f166208d = settingsVoicePrintUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f166208d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
