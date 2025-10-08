package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class y2 implements b {

    /* renamed from: a */
    public final /* synthetic */ z2 f141061a;

    public y2(z2 z2Var) {
        this.f141061a = z2Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.b
    public void a(int i16, int i17, String str, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: accept success! tryTriggerAcceptSucc %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "steve: accept failed errtype %d errcode %d", Integer.valueOf(i16), Integer.valueOf(i17));
        } else {
            i4 i4Var = this.f141061a.f141068e.f140707a;
            i4Var.Y.b(i4Var.f140822f);
        }
    }
}
