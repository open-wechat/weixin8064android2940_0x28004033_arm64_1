package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.az4;
import wq4.zy4;

/* loaded from: classes2.dex */
public class v extends com.tencent.mm.wallet_core.model.h1 {

    /* renamed from: q, reason: collision with root package name */
    public final int f167700q;

    public v(int i16, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new zy4();
        lVar.f66575b = new az4();
        lVar.f66577d = 1770;
        lVar.f66576c = "/cgi-bin/mmpay-bin/preaddplan";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        zy4 zy4Var = (zy4) oVarA.f66620a.f66594a;
        zy4Var.f416465d = i16;
        zy4Var.f416466e = i17;
        k(oVarA);
        this.f167700q = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiLqtPreAddPlan", "scene: %s, planId: %s", Integer.valueOf(i16), Integer.valueOf(i17));
    }
}
