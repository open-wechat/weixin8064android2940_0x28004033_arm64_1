package com.tencent.mm.plugin.downloader.model;

/* loaded from: classes9.dex */
public class k0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f91710d;

    /* renamed from: e */
    public final /* synthetic */ l0 f91711e;

    public k0(l0 l0Var, long j16) {
        this.f91711e = l0Var;
        this.f91710d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (g1 g1Var : l0.a(this.f91711e)) {
            g1Var.l(this.f91710d);
        }
    }
}
