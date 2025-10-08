package com.tencent.mm.plugin.fts.ui.widget;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes15.dex */
public class x0 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VoiceInputLayout f129992a;

    public x0(VoiceInputLayout voiceInputLayout) {
        this.f129992a = voiceInputLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        VoiceInputLayout voiceInputLayout = this.f129992a;
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            } else {
                m2.s("MicroMsg.VoiceInputLayout", "Recognized revealTime force finished %s", Integer.valueOf(voiceInputLayout.f129887f));
            }
        }
        int i17 = voiceInputLayout.f129887f;
        if (voiceInputLayout.f129887f != 3) {
            return;
        }
        voiceInputLayout.f129892n.removeMessages(0);
        voiceInputLayout.f129892n.removeMessages(1);
        gw0.d dVar = voiceInputLayout.f129886e;
        if (dVar != null) {
            dVar.cancel(true);
        }
        voiceInputLayout.k(true);
    }
}
