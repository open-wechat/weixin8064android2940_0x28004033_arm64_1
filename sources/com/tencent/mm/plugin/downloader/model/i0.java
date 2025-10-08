package com.tencent.mm.plugin.downloader.model;

import java.util.Vector;

/* loaded from: classes9.dex */
public class i0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f91689d;

    /* renamed from: e */
    public final /* synthetic */ l0 f91690e;

    public i0(l0 l0Var, long j16) {
        this.f91690e = l0Var;
        this.f91689d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (g1 g1Var : l0.a(this.f91690e)) {
            g1Var.p(this.f91689d);
        }
        Vector vector = l0.f91715a;
    }
}
