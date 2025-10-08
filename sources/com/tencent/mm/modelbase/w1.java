package com.tencent.mm.modelbase;

/* loaded from: classes8.dex */
public class w1 implements zq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f66729a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f66730b;

    public w1(x1 x1Var, boolean z16, int i16) {
        this.f66729a = z16;
        this.f66730b = i16;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        boolean z16 = this.f66729a;
        int i16 = this.f66730b;
        ((com.tencent.mm.plugin.appbrand.networking.f) ((sg0.v) nVar)).getClass();
        if (rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWeakNetReceiver.MMReceiver", "mmNetReceiver.onReceiveWeakNet(weak:" + z16 + ", rtt:" + i16 + ')', null);
            com.tencent.mm.plugin.appbrand.networking.h.f81110a = z16;
            int iA = com.tencent.mm.plugin.appbrand.networking.h.a();
            com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().M(new com.tencent.mm.plugin.appbrand.networking.g(iA != 4, iA));
        }
        return false;
    }
}
