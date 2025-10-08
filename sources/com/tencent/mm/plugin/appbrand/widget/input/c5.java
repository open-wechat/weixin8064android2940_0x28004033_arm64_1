package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes12.dex */
public class c5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d5 f86130d;

    public c5(d5 d5Var) {
        this.f86130d = d5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        d5 d5Var = this.f86130d;
        if (d5Var.f86155f) {
            w71.r rVarC = w71.s.c(d5Var.f86150a);
            w71.r rVar = d5Var.f86153d;
            if (rVar == null || Math.abs(rVar.f389521b - rVarC.f389521b) > 1.0f || Math.abs(d5Var.f86153d.f389522c - rVarC.f389522c) > 1.0f) {
                String str = d5Var.f86151b;
            } else {
                if (d5Var.f86154e == null) {
                    return;
                }
                d5Var.f86155f = false;
                d5Var.f86150a.removeCallbacks(d5Var.f86156g);
            }
        }
    }
}
