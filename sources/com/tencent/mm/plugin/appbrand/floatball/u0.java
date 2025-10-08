package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class u0 implements ji1.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73730a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f73731b;

    public u0(c1 c1Var, int i16) {
        this.f73731b = c1Var;
        this.f73730a = i16;
    }

    @Override // ji1.k0
    public void c(ji1.j0 j0Var) {
        boolean zH = j0Var.h();
        m2.j(this.f73731b.f73645v, "onClose, checkFloatBallPermission isOK:%b", Boolean.valueOf(zH));
        if (zH) {
            this.f73731b.E2(this.f73730a);
            c1.x2(this.f73731b, true);
            if (this.f73731b.B) {
                return;
            }
            this.f73731b.a0();
            this.f73731b.A = false;
            c1.w2(this.f73731b);
            return;
        }
        m2.s(this.f73731b.f73645v, "onClose, refuse permission, remove ball and stop background play", null);
        this.f73731b.a0();
        this.f73731b.A = false;
        this.f73731b.B = false;
        this.f73731b.C2();
        c1.x2(this.f73731b, false);
        this.f73731b.f87776n.q(true);
    }
}
