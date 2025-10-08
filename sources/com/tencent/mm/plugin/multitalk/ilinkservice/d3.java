package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class d3 implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i4 f140745a;

    public d3(i4 i4Var) {
        this.f140745a = i4Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.b
    public void a(int i16, int i17, String str, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: accept success, tryTriggerAcceptSucc %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "steve: accept failed errtype %d errcode %d", Integer.valueOf(i16), Integer.valueOf(i17));
        } else {
            i4 i4Var = this.f140745a;
            i4Var.Y.b(i4Var.f140822f);
        }
    }
}
