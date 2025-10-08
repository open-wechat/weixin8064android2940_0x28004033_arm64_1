package com.tencent.mm.plugin.voip.ui;

/* loaded from: classes13.dex */
public class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c1 f166897d;

    public b1(c1 c1Var) {
        this.f166897d = c1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c1 c1Var = this.f166897d;
        t0 t0Var = c1Var.f166902e;
        VoipViewFragment voipViewFragment = t0Var.f166945a;
        if (voipViewFragment == null || t0Var.f166948d) {
            return;
        }
        voipViewFragment.setVoicePlayDevice(c1Var.f166901d);
    }
}
