package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes15.dex */
public final class lp implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidInitUI f151793d;

    public lp(SettingsHearingAidInitUI settingsHearingAidInitUI) {
        this.f151793d = settingsHearingAidInitUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f151793d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
