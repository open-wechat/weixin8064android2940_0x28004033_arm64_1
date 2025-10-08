package com.tencent.mm.plugin.voiceprint.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class l0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoicePrintStateSettingUI f166205d;

    public l0(VoicePrintStateSettingUI voicePrintStateSettingUI) {
        this.f166205d = voicePrintStateSettingUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f166205d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
