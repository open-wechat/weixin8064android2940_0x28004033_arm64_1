package com.tencent.mm.plugin.downloader.model;

import java.util.Vector;

/* loaded from: classes9.dex */
public class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f91666d;

    /* renamed from: e */
    public final /* synthetic */ l0 f91667e;

    public f0(l0 l0Var, long j16) {
        this.f91667e = l0Var;
        this.f91666d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (g1 g1Var : l0.a(this.f91667e)) {
            g1Var.r(this.f91666d);
        }
        Vector vector = l0.f91715a;
    }
}
