package com.tencent.mm.plugin.voip.ui;

/* loaded from: classes13.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f166984d;

    public y0(t0 t0Var) {
        this.f166984d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        VoipViewFragment voipViewFragment = this.f166984d.f166945a;
        if (voipViewFragment == null || !voipViewFragment.c()) {
            return;
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        x0 x0Var = new x0(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(x0Var, 2000L, false);
    }
}
