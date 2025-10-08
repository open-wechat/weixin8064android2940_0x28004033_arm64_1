package com.tencent.mm.plugin.fts.ui.widget;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes15.dex */
public class z0 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VoiceInputLayout f129996a;

    public z0(VoiceInputLayout voiceInputLayout) {
        this.f129996a = voiceInputLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        VoiceInputLayout voiceInputLayout = this.f129996a;
        if (i16 == 0) {
            if (voiceInputLayout.f129887f != 2) {
                return;
            }
            voiceInputLayout.f129887f = 3;
            q3 q3Var = voiceInputLayout.f129892n;
            q3Var.removeMessages(0);
            q3Var.sendEmptyMessageDelayed(0, voiceInputLayout.f129889h);
            q3Var.sendEmptyMessageDelayed(1, voiceInputLayout.f129890i);
            voiceInputLayout.e(false);
            return;
        }
        if (i16 != 1) {
            return;
        }
        Bundle data = message.getData();
        int i17 = data.getInt("localCode");
        int i18 = data.getInt("errType");
        int i19 = data.getInt("errCode");
        voiceInputLayout.f129887f = 1;
        voiceInputLayout.j();
        c1 c1Var = voiceInputLayout.f129885d;
        if (c1Var != null) {
            ((g0) c1Var).a(i17, i18, i19);
        }
    }
}
