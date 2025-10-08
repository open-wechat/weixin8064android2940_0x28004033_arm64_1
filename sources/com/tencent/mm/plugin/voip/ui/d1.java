package com.tencent.mm.plugin.voip.ui;

/* loaded from: classes13.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f166905d;

    public d1(e1 e1Var) {
        this.f166905d = e1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e1 e1Var = this.f166905d;
        t0 t0Var = e1Var.f166908e;
        VoipViewFragment voipViewFragment = t0Var.f166945a;
        if (voipViewFragment == null || t0Var.f166948d) {
            return;
        }
        voipViewFragment.b(e1Var.f166907d);
    }
}
