package nt0;

/* loaded from: classes7.dex */
public abstract class g0 {
    public static void a(String str, boolean z16) {
        nh5.a.g(null, !com.tencent.mm.sdk.platformtools.x8.K0(str));
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.h1())) {
            return;
        }
        d3VarN.setType(d3VarN.getType() | 2048);
        b2.e0(d3VarN, true);
        if (z16) {
            if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(str) == null && d3VarN.o2()) {
                if (bu0.z.m(str)) {
                    if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p("officialaccounts") == null) {
                        com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3("officialaccounts");
                        p3Var.i2();
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().I(p3Var);
                    }
                    com.tencent.mm.storage.p3 p3Var2 = new com.tencent.mm.storage.p3(str);
                    p3Var2.u1(System.currentTimeMillis());
                    p3Var2.W1("officialaccounts");
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().I(p3Var2);
                } else if (bu0.z.g(str)) {
                    vj.o oVarB = bu0.z.b(str);
                    if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(oVarB.field_enterpriseFather) == null) {
                        com.tencent.mm.storage.p3 p3Var3 = new com.tencent.mm.storage.p3(oVarB.field_enterpriseFather);
                        p3Var3.i2();
                        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().I(p3Var3);
                    }
                    com.tencent.mm.storage.p3 p3Var4 = new com.tencent.mm.storage.p3(str);
                    p3Var4.u1(System.currentTimeMillis());
                    p3Var4.W1(oVarB.G0());
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().I(p3Var4);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizConversationLogic", "setPlacedTop username = " + str, null);
            }
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().U(str);
        }
    }
}
