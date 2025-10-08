package com.tencent.mm.plugin.voiceprint.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class a implements xc4.a0 {

    /* renamed from: a */
    public final /* synthetic */ BaseVoicePrintUI f166173a;

    public a(BaseVoicePrintUI baseVoicePrintUI) {
        this.f166173a = baseVoicePrintUI;
    }

    public void a() {
        BaseVoicePrintUI baseVoicePrintUI = this.f166173a;
        xc4.d0 d0Var = baseVoicePrintUI.f166111m;
        dw0.m0 m0Var = d0Var.f422391a;
        if (m0Var != null) {
            m0Var.stopRecord();
            m2.e("MicroMsg.VoicePrintRecoder", "Reset recorder.stopReocrd", null);
        }
        d0Var.f422392b = "";
        d0Var.f422394d = 0;
        d0Var.f422393c = 0L;
        d0Var.f422396f.B(true);
        m2.e("MicroMsg.BaseVoicePrintUI", "record stop on error", null);
        baseVoicePrintUI.f166113o = null;
        x3.h(new f(baseVoicePrintUI));
    }
}
