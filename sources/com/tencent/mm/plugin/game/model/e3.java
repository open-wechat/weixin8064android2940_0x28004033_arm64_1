package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class e3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f131868d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f131869e;

    public e3(String str, LinkedList linkedList, e1 e1Var, e1 e1Var2, e1 e1Var3, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetGameIndexDownloadGuidance", "lang = " + str + ", installedApp list size: " + linkedList.size(), null);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetGameIndexDownloadGuidance", "install id:[%s]", (String) it.next());
        }
        vv2.d2 d2Var = new vv2.d2();
        d2Var.f386328d = str;
        d2Var.f386329e = linkedList;
        String strD = f.d(com.tencent.mm.sdk.platformtools.a3.f181960a);
        strD = x8.K0(v.f132054a) ? x8.K0(strD) ? x8.c0(com.tencent.mm.sdk.platformtools.a3.f181960a) : strD : v.f132054a;
        d2Var.f386330f = strD;
        e1Var = e1Var == null ? e1Var2 != null ? e1Var2 : e1Var3 != null ? e1Var3 : null : e1Var;
        vv2.h0 h0Var = new vv2.h0();
        d2Var.f386331g = h0Var;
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
        d2Var.f386332h = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().m1();
        d2Var.f386333i = z16;
        d2Var.f386334m = com.tencent.mm.sdk.platformtools.a0.c() ? 1 : 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetGameIndexDownloadGuidance", "Country Code: %s", strD);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = d2Var;
        lVar.f66575b = new vv2.e2();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getgameindexdownloadguidance";
        lVar.f66577d = 2586;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f131868d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f131869e = u0Var;
        return dispatch(sVar, this.f131868d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2586;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetGameIndexDownloadGuidance", "errType = " + i17 + ", errCode = " + i18, null);
        this.f131869e.onSceneEnd(i17, i18, str, this);
    }
}
