package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;

/* loaded from: classes15.dex */
public final class jp implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidInitUI f151720d;

    public jp(SettingsHearingAidInitUI settingsHearingAidInitUI) {
        this.f151720d = settingsHearingAidInitUI;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidInitUI", "requestAudioFocus onPause: loss focus\uff0ccanDuck is " + z16, null);
        Intent intent = new Intent("hearing_aid_message");
        intent.putExtra("isGetFocus", false);
        u4.d.a(this.f151720d.getContext()).c(intent);
    }

    @Override // ho4.f
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidInitUI", "requestAudioFocus onResume: gain focus", null);
        Intent intent = new Intent("hearing_aid_message");
        intent.putExtra("isGetFocus", true);
        u4.d.a(this.f151720d.getContext()).c(intent);
    }

    @Override // ho4.f
    public void onStop() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidInitUI", "requestAudioFocus onStop: loss focus", null);
    }
}
