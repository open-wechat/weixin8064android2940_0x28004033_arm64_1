package com.tencent.mm.plugin.voiceprint.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public class v implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoiceLoginUI f166222d;

    public v(VoiceLoginUI voiceLoginUI) {
        this.f166222d = voiceLoginUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f166222d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
