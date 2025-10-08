package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class d3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f131834d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f131835e;

    public d3(String str, LinkedList linkedList, e1 e1Var, e1 e1Var2, e1 e1Var3, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetGameIndex4", "lang = " + str + ", installedApp list size: " + linkedList.size(), null);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetGameIndex4", "install id:[%s]", (String) it.next());
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vv2.z1();
        lVar.f66575b = new vv2.a2();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getgameindex4";
        lVar.f66577d = 2994;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f131835e = oVarA;
        vv2.z1 z1Var = (vv2.z1) oVarA.f66620a.f66594a;
        z1Var.f386932d = str;
        z1Var.f386933e = linkedList;
        String strD = f.d(com.tencent.mm.sdk.platformtools.a3.f181960a);
        strD = x8.K0(v.f132054a) ? x8.K0(strD) ? x8.c0(com.tencent.mm.sdk.platformtools.a3.f181960a) : strD : v.f132054a;
        z1Var.f386934f = strD;
        e1Var = e1Var == null ? e1Var2 != null ? e1Var2 : e1Var3 != null ? e1Var3 : null : e1Var;
        vv2.h0 h0Var = new vv2.h0();
        z1Var.f386935g = h0Var;
        if (e1Var != null) {
            h0Var.f386450d = e1Var.W1.f131975a;
            h0Var.f386451e = e1Var.field_appId;
            h0Var.f386453g = e1Var.M2;
            h0Var.f386454h = e1Var.L2;
        }
        if (e1Var2 != null) {
            h0Var.f386452f |= 1;
        }
        if (e1Var3 != null) {
            h0Var.f386452f |= 2;
        }
        z1Var.f386936h = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().m1();
        z1Var.f386937i = z16;
        z1Var.f386938m = com.tencent.mm.sdk.platformtools.a0.c() ? 1 : 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetGameIndex4", "Country Code: %s", strD);
        if (x8.K0(z1Var.f386934f) || "CN".equalsIgnoreCase(z1Var.f386934f)) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(860L, 7L, 1L, false);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f131834d = u0Var;
        return dispatch(sVar, this.f131835e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2994;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetGameIndex4", "errType = " + i17 + ", errCode = " + i18, null);
        this.f131834d.onSceneEnd(i17, i18, str, this);
    }
}
