package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class q3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f140949d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i4 f140950e;

    public q3(i4 i4Var, int i16) {
        this.f140950e = i4Var;
        this.f140949d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f140950e;
        int i16 = this.f140949d;
        if (i16 == 101) {
            i4Var.f140852x0 = 1;
            i4Var.f140835p0 = false;
            String str = i4Var.f140855y0;
            c0 c0Var = i4Var.f140822f;
            w wVarB = c0Var.b(str);
            ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(i4Var.f140828i.a((int) i4Var.f140830l1, c0Var.f140719d, c0Var.f140723h, c0Var.f140717b, i4Var.f140855y0, wVarB != null ? wVarB.f141040b : null, null), new p3(this));
            long j16 = c0Var.f140717b;
        } else if (i16 == 102) {
            i4Var.f140852x0 = 2;
            i4Var.f140835p0 = false;
        } else if (i16 != 104) {
            i4Var.f140852x0 = 0;
        } else {
            i4Var.f140852x0 = 0;
        }
        g0.f140784c.SwitchAV(i4Var.M1 ? 1 : 0, i4Var.f140835p0 ? 1 : 0, i4Var.f140852x0);
    }
}
