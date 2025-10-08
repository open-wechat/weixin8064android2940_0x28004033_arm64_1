package com.tencent.mm.plugin.wallet.balance.model.lqt;

import wq4.t86;
import wq4.ue4;
import wq4.ve4;

/* loaded from: classes8.dex */
public class c extends com.tencent.mm.modelbase.i {
    public c(t86 t86Var) {
        ue4 ue4Var = new ue4();
        ue4Var.f411566f = t86Var;
        ue4Var.f411564d = (int) System.currentTimeMillis();
        ue4Var.f411567g = b3.f167597a;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ue4Var;
        lVar.f66575b = new ve4();
        lVar.f66577d = 1640;
        lVar.f66576c = "/cgi-bin/mmpay-bin/lqtlqautoin/modifytrantime";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        Object[] objArr = new Object[1];
        objArr[0] = t86Var != null ? Integer.valueOf(t86Var.f410587d) : "null";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiLqtAutoChargeModifyTime", "modify time: %s", objArr);
    }
}
