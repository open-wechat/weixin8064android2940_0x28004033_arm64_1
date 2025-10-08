package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f140992d;

    public t0(u0 u0Var) {
        this.f140992d = u0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "mRecvInviteOtherDevice notify, dismiss view", null);
        u0 u0Var = this.f140992d;
        i4 i4Var = u0Var.f141026a.f141033e.f141045a;
        i4Var.f140820e.c(12, i4Var.K);
        i4 i4Var2 = u0Var.f141026a.f141033e.f141045a;
        i4Var2.f140820e.c(13, i4Var2.L);
        i4 i4Var3 = u0Var.f141026a.f141033e.f141045a;
        i4Var3.f140820e.c(17, i4Var3.R);
        u0Var.f141026a.f141033e.f141045a.t();
        i4 i4Var4 = u0Var.f141026a.f141033e.f141045a;
        i4Var4.f140832n = 0;
        i4Var4.S = false;
        c cVar = i4Var4.Y;
        String str = i4Var4.f140836p1;
        cVar.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new n(cVar, str));
    }
}
