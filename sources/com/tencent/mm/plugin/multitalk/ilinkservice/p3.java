package com.tencent.mm.plugin.multitalk.ilinkservice;

import wq4.kn6;

/* loaded from: classes5.dex */
public class p3 implements com.tencent.mm.ipcinvoker.wx_extension.v {
    public p3(q3 q3Var) {
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        kn6 kn6Var = (kn6) oVar.f66621b.f66604a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "videoScreenSharingStart callback roomId %d errCode %d checkRet %d", Long.valueOf(kn6Var.f403293d), Integer.valueOf(i17), Integer.valueOf(kn6Var.f403294e));
    }
}
