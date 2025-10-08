package com.tencent.mm.pluginsdk.ui;

import android.os.Bundle;
import android.os.Message;

/* loaded from: classes13.dex */
public class v3 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VoiceInputLayout f181569a;

    public v3(VoiceInputLayout voiceInputLayout) {
        this.f181569a = voiceInputLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        VoiceInputLayout voiceInputLayout = this.f181569a;
        if (i16 == 0) {
            if (voiceInputLayout.f179565g != 2) {
                return;
            }
            voiceInputLayout.f179565g = 3;
            com.tencent.mm.sdk.platformtools.q3 q3Var = voiceInputLayout.f179570o;
            q3Var.removeMessages(0);
            q3Var.sendEmptyMessageDelayed(0, voiceInputLayout.f179567i);
            q3Var.sendEmptyMessageDelayed(1, voiceInputLayout.f179568m);
            voiceInputLayout.d(false);
            return;
        }
        if (i16 != 1) {
            return;
        }
        Bundle data = message.getData();
        int i17 = data.getInt("localCode");
        int i18 = data.getInt("errType");
        int i19 = data.getInt("errCode");
        voiceInputLayout.f179565g = 1;
        voiceInputLayout.f();
        y3 y3Var = voiceInputLayout.f179562d;
        if (y3Var != null) {
            y3Var.g(i17, i18, i19);
        }
    }
}
