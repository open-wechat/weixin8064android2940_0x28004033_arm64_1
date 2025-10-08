package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f140954d;

    public r0(s0 s0Var) {
        this.f140954d = s0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "recv timeout invite", null);
        s0 s0Var = this.f140954d;
        i4 i4Var = s0Var.f140976a.f141033e.f141045a;
        i4Var.f140820e.c(12, i4Var.K);
        i4 i4Var2 = s0Var.f140976a.f141033e.f141045a;
        i4Var2.f140820e.c(13, i4Var2.L);
        s0Var.f140976a.f141033e.f141045a.t();
    }
}
