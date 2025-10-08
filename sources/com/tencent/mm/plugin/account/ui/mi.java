package com.tencent.mm.plugin.account.ui;

import android.content.Intent;

/* loaded from: classes.dex */
public final class mi implements com.tencent.mm.ui.rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VoicePhoneLanguageTipsUI f69707a;

    public mi(VoicePhoneLanguageTipsUI voicePhoneLanguageTipsUI) {
        this.f69707a = voicePhoneLanguageTipsUI;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        String stringExtra;
        VoicePhoneLanguageTipsUI voicePhoneLanguageTipsUI = this.f69707a;
        if (intent != null && (stringExtra = intent.getStringExtra("INTENT_KEY_LANGUAGE_CODE")) != null) {
            voicePhoneLanguageTipsUI.getClass();
            voicePhoneLanguageTipsUI.f69381m = stringExtra;
        }
        int i17 = VoicePhoneLanguageTipsUI.f69375n;
        voicePhoneLanguageTipsUI.L6();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoicePhoneLanguageTipsUI", "resultCode: " + i16 + ' ', null);
    }
}
