package com.tencent.mm.pluginsdk.ui;

import android.view.KeyEvent;

/* loaded from: classes7.dex */
public class p3 implements k0 {

    /* renamed from: a */
    public final /* synthetic */ VoiceInputFooter f180617a;

    public p3(VoiceInputFooter voiceInputFooter) {
        this.f180617a = voiceInputFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        try {
            this.f180617a.f179553q.m(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VoiceInputFooter", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        VoiceInputFooter voiceInputFooter = this.f180617a;
        voiceInputFooter.f179553q.getInputConnection().sendKeyEvent(new KeyEvent(0, 67));
        voiceInputFooter.f179553q.getInputConnection().sendKeyEvent(new KeyEvent(1, 67));
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
