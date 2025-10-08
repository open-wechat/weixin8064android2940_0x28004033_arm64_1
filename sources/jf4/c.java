package jf4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;
import wq4.le6;
import wq4.me6;

/* loaded from: classes2.dex */
public class c extends h1 {
    public c(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        le6 le6Var = new le6();
        le6Var.f404013e = str;
        le6Var.f404014f = System.currentTimeMillis();
        lVar.f66574a = le6Var;
        lVar.f66575b = new me6();
        lVar.f66576c = "/cgi-bin/mmpay-bin/mktuncheckmchservicepos";
        lVar.f66577d = 2595;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiUnCheckMchServicePos", "CgiUnCheckMchServicePos: %s", str);
    }
}
