package com.tencent.mm.pluginsdk.ui;

import android.os.Message;

/* loaded from: classes13.dex */
public class t3 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VoiceInputLayout f180891a;

    public t3(VoiceInputLayout voiceInputLayout) {
        this.f180891a = voiceInputLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        VoiceInputLayout voiceInputLayout = this.f180891a;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VoiceInputLayout", "Recognized revealTime force finished %s", Integer.valueOf(voiceInputLayout.f179565g));
            }
        }
        int i17 = voiceInputLayout.f179565g;
        if (voiceInputLayout.f179565g != 3) {
            return;
        }
        voiceInputLayout.f179570o.removeMessages(0);
        voiceInputLayout.f179570o.removeMessages(1);
        gw0.v vVar = voiceInputLayout.f179563e;
        if (vVar != null) {
            vVar.cancel(true);
        }
        voiceInputLayout.h(true);
    }
}
