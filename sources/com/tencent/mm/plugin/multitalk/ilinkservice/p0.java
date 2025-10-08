package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f140939d;

    public p0(q0 q0Var) {
        this.f140939d = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "ack succ, enter view", null);
        q0 q0Var = this.f140939d;
        i4 i4Var = q0Var.f140944a.f141033e.f141045a;
        i4Var.f140820e.c(12, i4Var.K);
        i4 i4Var2 = q0Var.f140944a.f141033e.f141045a;
        i4Var2.f140820e.c(13, i4Var2.L);
        i4 i4Var3 = q0Var.f140944a.f141033e.f141045a;
        c cVar = i4Var3.Y;
        cVar.f140713a.G(cVar.a(i4Var3.f140822f));
        q0Var.f140944a.f141033e.f141045a.f140832n = 3;
    }
}
