package com.tencent.mm.plugin.setting.ui.setting;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class g9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsCareModeIntro f151605d;

    public g9(SettingsCareModeIntro settingsCareModeIntro) {
        this.f151605d = settingsCareModeIntro;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppCompatActivity context = this.f151605d.getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.d(R.string.f48114nx0);
        b4Var.b(R.raw.check_mark_regular);
        b4Var.c();
    }
}
