package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.g53;
import wq4.h53;

/* loaded from: classes2.dex */
public class g extends com.tencent.mm.modelbase.i {
    public g(long j16, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new g53();
        lVar.f66575b = new h53();
        lVar.f66577d = 5075;
        lVar.f66576c = "/cgi-bin/mmpay-bin/getdistributepreview";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        g53 g53Var = (g53) oVarA.f66620a.f66594a;
        g53Var.f399629d = j16;
        g53Var.f399630e = i16;
        g53Var.f399631f = b3.f167597a;
        k(oVarA);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiLqtGetDistributePreview", "init amount: %s, scene: %s", Long.valueOf(j16), Integer.valueOf(i16));
    }
}
