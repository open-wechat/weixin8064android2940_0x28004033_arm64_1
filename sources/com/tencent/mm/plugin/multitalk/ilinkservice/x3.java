package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes5.dex */
public class x3 implements b {
    public x3(y3 y3Var) {
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.b
    public void a(int i16, int i17, String str, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: talk success! tryTriggerJoinSucc %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 0 && i17 == 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "steve: talk failed errtype %d errcode %d", Integer.valueOf(i16), Integer.valueOf(i17));
    }
}
