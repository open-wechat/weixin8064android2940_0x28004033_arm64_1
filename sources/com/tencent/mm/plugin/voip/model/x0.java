package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f166870d;

    public x0(g1 g1Var) {
        this.f166870d = g1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g1 g1Var = this.f166870d;
        int i16 = g1Var.W + 1;
        g1Var.W = i16;
        if (g1Var.f166478x.F1 != 0 || i16 > 10) {
            g1Var.n();
            de5.c cVar = g1Var.V;
            if (cVar != null) {
                cVar.cancel(false);
                g1Var.V = null;
            }
        }
    }
}
