package jf4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;
import wq4.my;
import wq4.ny;

/* loaded from: classes2.dex */
public class a extends h1 {
    public a(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        my myVar = new my();
        myVar.f405247e = str;
        myVar.f405248f = System.currentTimeMillis();
        lVar.f66574a = myVar;
        lVar.f66575b = new ny();
        lVar.f66576c = "/cgi-bin/mmpay-bin/mktcheckmchservicepos";
        lVar.f66577d = 2553;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiCheckMchServicePos", "CgiCheckMchServicePos: %s", str);
    }
}
