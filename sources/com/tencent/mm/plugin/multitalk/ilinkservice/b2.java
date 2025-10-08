package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class b2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c2 f140710d;

    public b2(c2 c2Var, int i16) {
        this.f140710d = c2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c2 c2Var = this.f140710d;
        i4 i4Var = c2Var.f140730a;
        boolean z16 = i4Var.f140819d2;
        i4 i4Var2 = c2Var.f140730a;
        if (z16) {
            i4Var.V();
        } else {
            i4Var.f140831m.postDelayed(new h4(i4Var.f140829i2), 1000L);
            i4Var2.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "It should launch timer about uninit engine! isUninitEngineWhenCallEnd %b, mIsNotSendBanner %b", Boolean.FALSE, Boolean.valueOf(i4Var2.f140819d2));
        }
        c cVar = i4Var2.Y;
        cVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILink2MtCallBack", "onCallEndMultiTalk", null);
        com.tencent.mm.sdk.platformtools.x3.h(new j(cVar));
        if (i4Var2.f140832n != 1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Multitalk.ILinkService", "hy: current not in room", null);
            i4Var2.getClass();
            i4Var2.f140832n = 0;
            i4Var2.S = false;
            return;
        }
        i4Var2.getClass();
        i4Var2.f140842s1 = false;
        i4Var2.f140844t1 = false;
        i4Var2.f140832n = 0;
        i4Var2.S = false;
    }
}
