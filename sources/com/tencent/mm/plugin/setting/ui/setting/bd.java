package com.tencent.mm.plugin.setting.ui.setting;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class bd implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ SettingsHearingAidInitUI f151420a;

    public bd(SettingsHearingAidInitUI settingsHearingAidInitUI) {
        this.f151420a = settingsHearingAidInitUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        mp3.a.a(false);
        SettingsHearingAidInitUI settingsHearingAidInitUI = this.f151420a;
        AppCompatActivity context = settingsHearingAidInitUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((z8) d05.z.f207384a.a(context).a(z8.class)).f152261f = false;
        AppCompatActivity context2 = settingsHearingAidInitUI.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((z8) d05.z.f207384a.a(context2).a(z8.class)).I3();
    }
}
