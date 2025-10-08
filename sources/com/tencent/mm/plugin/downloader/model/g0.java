package com.tencent.mm.plugin.downloader.model;

import java.util.Vector;

/* loaded from: classes9.dex */
public class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f91676d;

    /* renamed from: e */
    public final /* synthetic */ String f91677e;

    /* renamed from: f */
    public final /* synthetic */ boolean f91678f;

    /* renamed from: g */
    public final /* synthetic */ l0 f91679g;

    public g0(l0 l0Var, long j16, String str, boolean z16) {
        this.f91679g = l0Var;
        this.f91676d = j16;
        this.f91677e = str;
        this.f91678f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (g1 g1Var : l0.a(this.f91679g)) {
            g1Var.f(this.f91676d, this.f91677e, this.f91678f);
        }
        Vector vector = l0.f91715a;
    }
}
