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
import wq4.rv2;
import wq4.sv2;

/* loaded from: classes8.dex */
public class c extends h1 {
    public c(String str, String str2, int i16, int i17) {
        rv2 rv2Var = new rv2();
        rv2Var.f409321d = str;
        rv2Var.f409322e = str2;
        rv2Var.f409325h = i16;
        rv2Var.f409326i = i17;
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(w1.s(), true);
        if (d3VarN != null) {
            rv2Var.f409323f = d3VarN.x3();
            rv2Var.f409324g = d3VarN.v3();
        }
        l lVar = new l();
        lVar.f66574a = rv2Var;
        lVar.f66575b = new sv2();
        lVar.f66577d = 4787;
        lVar.f66576c = "/cgi-bin/mmpay-bin/foreignhbreceive";
        o oVarA = lVar.a();
        oVarA.setIsUserCmd(true);
        k(oVarA);
        m2.j("MicroMsg.CgiHKHbReceive", "nativeUrl: %s, sendId: %s", str, str2);
    }
}
