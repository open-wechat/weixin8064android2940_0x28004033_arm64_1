package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.process.KillProcessHelperActivity;

/* loaded from: classes7.dex */
public class f9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsCareModeIntro f151559d;

    public f9(SettingsCareModeIntro settingsCareModeIntro) {
        this.f151559d = settingsCareModeIntro;
    }

    @Override // java.lang.Runnable
    public void run() {
        new Intent().putExtra("Intro_Need_Clear_Top ", true);
        qo4.r1 r1VarB = hp3.g.b();
        AppCompatActivity context = this.f151559d.getContext();
        ((com.tencent.mm.app.p7) r1VarB).getClass();
        KillProcessHelperActivity.f181689d.a(context, false);
    }
}
