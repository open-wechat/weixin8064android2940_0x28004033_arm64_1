package com.tencent.mm.plugin.downloader.model;

import java.util.Vector;

/* loaded from: classes9.dex */
public class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f91659d;

    /* renamed from: e */
    public final /* synthetic */ String f91660e;

    /* renamed from: f */
    public final /* synthetic */ l0 f91661f;

    public e0(l0 l0Var, long j16, String str) {
        this.f91661f = l0Var;
        this.f91659d = j16;
        this.f91660e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (g1 g1Var : l0.a(this.f91661f)) {
            g1Var.o(this.f91659d, this.f91660e);
        }
        Vector vector = l0.f91715a;
    }
}
