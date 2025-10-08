package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.nh5;
import wq4.rz2;
import wq4.sz2;

/* loaded from: classes6.dex */
public abstract class i0 {
    public static com.tencent.mm.modelbase.o a(com.tencent.mm.modelbase.o oVar) {
        if (a3.q() && rg0.j1.a()) {
            rz2 rz2Var = (rz2) oVar.f66620a.f66594a;
            rg0.j1.i();
            String str = (String) rg0.j1.u().d().l(46, null);
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            nh5 nh5Var = new nh5();
            nh5Var.d(x8.h(str));
            rz2Var.f409404e = nh5Var;
            rg0.j1.i();
            String str2 = (String) rg0.j1.u().d().l(72, null);
            String str3 = str2 != null ? str2 : "";
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(x8.h(str3));
            rz2Var.f409414r = nh5Var2;
        }
        return oVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.modelbase.o b(java.lang.String r9, int r10) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelsimple.i0.b(java.lang.String, int):com.tencent.mm.modelbase.o");
    }

    public static com.tencent.mm.modelbase.o c(h0 h0Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new rz2();
        lVar.f66575b = new sz2();
        switch (h0Var.ordinal()) {
            case 1:
                lVar.f66576c = "/cgi-bin/micromsg-bin/geta8key";
                lVar.f66577d = 233;
                lVar.f66578e = 155;
                lVar.f66579f = 1000000155;
                break;
            case 2:
                lVar.f66576c = "/cgi-bin/micromsg-bin/mp-geta8key";
                lVar.f66577d = 238;
                lVar.f66578e = 345;
                lVar.f66579f = 1000000345;
                break;
            case 3:
                lVar.f66576c = "/cgi-bin/micromsg-bin/pay-geta8key";
                lVar.f66577d = 835;
                lVar.f66578e = u51.q.CTRL_INDEX;
                lVar.f66579f = 1000000346;
                lVar.f66588o = 2;
                break;
            case 4:
                lVar.f66576c = "/cgi-bin/micromsg-bin/minor-geta8key";
                lVar.f66577d = c61.l.CTRL_INDEX;
                lVar.f66578e = 387;
                lVar.f66579f = 1000000387;
                break;
            case 5:
                lVar.f66576c = "/cgi-bin/micromsg-bin/3rd-geta8key";
                lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.contact.j.CTRL_INDEX;
                lVar.f66578e = j61.s0.CTRL_INDEX;
                lVar.f66579f = 1000000388;
                break;
            case 6:
                lVar.f66576c = "/cgi-bin/mmpay-bin/pay3rd-geta8key";
                lVar.f66577d = 14531;
                lVar.f66578e = 0;
                lVar.f66579f = 0;
                lVar.f66588o = 2;
                break;
            default:
                lVar.f66576c = "/cgi-bin/micromsg-bin/3rd-geta8key";
                lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.contact.j.CTRL_INDEX;
                lVar.f66578e = j61.s0.CTRL_INDEX;
                lVar.f66579f = 1000000388;
                break;
        }
        return lVar.a();
    }
}
