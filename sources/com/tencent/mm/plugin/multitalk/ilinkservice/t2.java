package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class t2 implements b {

    /* renamed from: a */
    public final /* synthetic */ u2 f140998a;

    public t2(u2 u2Var) {
        this.f140998a = u2Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.b
    public void a(int i16, int i17, String str, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: accept success! tryTriggerAcceptSucc %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "steve: accept failed errtype %d errcode %d", Integer.valueOf(i16), Integer.valueOf(i17));
        } else {
            i4 i4Var = this.f140998a.f141028d.f141036a;
            i4Var.Y.b(i4Var.f140822f);
        }
    }
}
