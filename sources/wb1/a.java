package wb1;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.d4;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.n7;
import com.tencent.mm.storage.o7;
import com.tencent.mm.storage.p3;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class a implements n7 {
    @Override // com.tencent.mm.storage.n7
    public void c(p3 p3Var, o7 o7Var) {
        if (p3Var == null || x8.K0(p3Var.l1())) {
            return;
        }
        String strL1 = p3Var.l1();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(strL1, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            m2.e("MicroMsg.AppBrandConversionExtension", "contact is null or contactId is 0 for %s", strL1);
            return;
        }
        if (d3.z3(strL1) && !d3.q4(strL1)) {
            m2.j("MicroMsg.AppBrandConversionExtension", "this conversation is a app brand contact!", null);
            p3Var.W1("appbrandcustomerservicemsg");
            ((qw4.a) ((d4) n0.c(d4.class))).aa(p3Var);
        } else if (d3.B3(strL1)) {
            m2.j("MicroMsg.AppBrandConversionExtension", "appBrandSuperConv is created", null);
            p3Var.W1(null);
        }
    }
}
