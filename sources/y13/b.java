package y13;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.wallet_core.model.h1;
import nt0.w1;
import r53.i3;
import rg0.j1;
import wq4.ov2;
import wq4.pv2;

/* loaded from: classes9.dex */
public class b extends h1 {
    public b(String str, String str2, String str3, int i16, int i17, String str4) {
        ov2 ov2Var = new ov2();
        ov2Var.f406829d = str;
        ov2Var.f406830e = str2;
        ov2Var.f406831f = str3;
        ov2Var.f406835m = i16;
        ov2Var.f406836n = i17;
        ov2Var.f406834i = str4;
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(w1.s(), true);
        if (d3VarN != null) {
            ov2Var.f406832g = d3VarN.x3();
            ov2Var.f406833h = d3VarN.v3();
        }
        l lVar = new l();
        lVar.f66574a = ov2Var;
        lVar.f66575b = new pv2();
        lVar.f66577d = 4583;
        lVar.f66576c = "/cgi-bin/mmpay-bin/foreignhbopen";
        o oVarA = lVar.a();
        oVarA.setIsUserCmd(true);
        k(oVarA);
        m2.j("MicroMsg.CgiHKHbOpen", "nativeUrl: %s, sendId: %s, username: %s", str, str2, str3);
    }
}
