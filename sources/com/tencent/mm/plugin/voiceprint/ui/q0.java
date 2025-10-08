package com.tencent.mm.plugin.voiceprint.ui;

import y45.u1;

/* loaded from: classes.dex */
public final class q0 implements u1 {

    /* renamed from: a */
    public final /* synthetic */ VoicePrintStateSettingUI f166214a;

    public q0(VoicePrintStateSettingUI voicePrintStateSettingUI) {
        this.f166214a = voicePrintStateSettingUI;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        int i16 = VoicePrintStateSettingUI.f166146g;
        VoicePrintStateSettingUI voicePrintStateSettingUI = this.f166214a;
        voicePrintStateSettingUI.getClass();
        voicePrintStateSettingUI.L6(z16 ? 1 : 2);
    }
}
