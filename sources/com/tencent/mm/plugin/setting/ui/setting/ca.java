package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public class ca implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsChattingBackgroundUI f151445d;

    public ca(SettingsChattingBackgroundUI settingsChattingBackgroundUI) {
        this.f151445d = settingsChattingBackgroundUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f151445d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
