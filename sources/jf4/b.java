package jf4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;
import wq4.fv2;
import wq4.gv2;

/* loaded from: classes8.dex */
public class b extends h1 {
    public b(String str, int i16, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        fv2 fv2Var = new fv2();
        fv2Var.f399416e = str;
        fv2Var.f399417f = i16;
        fv2Var.f399418g = i17;
        lVar.f66574a = fv2Var;
        lVar.f66575b = new gv2();
        lVar.f66576c = "/cgi-bin/mmpay-bin/mktfollowcardbdmch";
        lVar.f66577d = 2720;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiFollowCardBDMch", "CgiFollowCardBDMch: %s, %s, %s", str, Integer.valueOf(i16), Integer.valueOf(i17));
    }
}
