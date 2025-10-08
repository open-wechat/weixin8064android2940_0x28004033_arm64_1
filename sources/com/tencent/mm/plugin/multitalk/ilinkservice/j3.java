package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class j3 implements b {

    /* renamed from: a */
    public final /* synthetic */ k3 f140863a;

    public j3(k3 k3Var) {
        this.f140863a = k3Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.b
    public void a(int i16, int i17, String str, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: join success! tryTriggerJoinSucc %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "steve: join failed errtype %d errcode %d", Integer.valueOf(i16), Integer.valueOf(i17));
        } else {
            i4 i4Var = this.f140863a.f140875e.f141031c;
            i4Var.Y.b(i4Var.f140822f);
        }
    }
}
