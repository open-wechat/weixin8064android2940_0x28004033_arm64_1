package com.tencent.mm.plugin.downloader.model;

import java.util.Vector;

/* loaded from: classes9.dex */
public class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f91681d;

    /* renamed from: e */
    public final /* synthetic */ int f91682e;

    /* renamed from: f */
    public final /* synthetic */ boolean f91683f;

    /* renamed from: g */
    public final /* synthetic */ l0 f91684g;

    public h0(l0 l0Var, long j16, int i16, boolean z16) {
        this.f91684g = l0Var;
        this.f91681d = j16;
        this.f91682e = i16;
        this.f91683f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (g1 g1Var : l0.a(this.f91684g)) {
            g1Var.b(this.f91681d, this.f91682e, this.f91683f);
        }
        Vector vector = l0.f91715a;
    }
}
