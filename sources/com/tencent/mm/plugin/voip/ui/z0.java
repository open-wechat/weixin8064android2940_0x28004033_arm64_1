package com.tencent.mm.plugin.voip.ui;

/* loaded from: classes13.dex */
public class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a1 f166986d;

    public z0(a1 a1Var) {
        this.f166986d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        t0 t0Var = this.f166986d.f166895d;
        VoipViewFragment voipViewFragment = t0Var.f166945a;
        if (voipViewFragment == null || t0Var.f166948d) {
            return;
        }
        voipViewFragment.d();
    }
}
