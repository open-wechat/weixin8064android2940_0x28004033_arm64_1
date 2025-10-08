package com.tencent.mm.ui.chatting.component;

import android.view.View;

/* loaded from: classes7.dex */
public class al implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f186996d;

    /* renamed from: e */
    public final /* synthetic */ VoiceComponent$3 f186997e;

    public al(VoiceComponent$3 voiceComponent$3, boolean z16) {
        this.f186997e = voiceComponent$3;
        this.f186996d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        VoiceComponent$3 voiceComponent$3 = this.f186997e;
        voiceComponent$3.f186944d.f186947d.G();
        if (this.f186996d) {
            ((View) voiceComponent$3.f186944d.f188260m.get()).performClick();
        }
    }
}
