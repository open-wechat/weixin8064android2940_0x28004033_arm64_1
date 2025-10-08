package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class r1 implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i4 f140955a;

    public r1(i4 i4Var) {
        this.f140955a = i4Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.b
    public void a(int i16, int i17, String str, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: talk success! tryTriggerInviteSucc %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "steve: trigger invite  failed errtype %d errcode %d", Integer.valueOf(i16), Integer.valueOf(i17));
            return;
        }
        i4 i4Var = this.f140955a;
        c cVar = i4Var.Y;
        cVar.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new g(cVar, i4Var.f140822f));
    }
}
