package com.tencent.mm.plugin.downloader.model;

import java.util.Vector;

/* loaded from: classes9.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f91650d;

    /* renamed from: e */
    public final /* synthetic */ String f91651e;

    /* renamed from: f */
    public final /* synthetic */ l0 f91652f;

    public d0(l0 l0Var, long j16, String str) {
        this.f91652f = l0Var;
        this.f91650d = j16;
        this.f91651e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (g1 g1Var : l0.a(this.f91652f)) {
            g1Var.q(this.f91650d, this.f91651e);
        }
        Vector vector = l0.f91715a;
    }
}
