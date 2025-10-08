package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class k1 implements b {

    /* renamed from: a */
    public final /* synthetic */ l1 f140871a;

    public k1(l1 l1Var) {
        this.f140871a = l1Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.b
    public void a(int i16, int i17, String str, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: talk success! tryTriggerInviteSucc %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "steve: invite failed errtype %d errcode %d", Integer.valueOf(i16), Integer.valueOf(i17));
            return;
        }
        i4 i4Var = this.f140871a.f140886e.f140918a;
        c cVar = i4Var.Y;
        cVar.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new g(cVar, i4Var.f140822f));
    }
}
