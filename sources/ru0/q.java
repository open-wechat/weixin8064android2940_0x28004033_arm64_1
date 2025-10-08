package ru0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.i03;
import wq4.j03;

/* loaded from: classes4.dex */
public class q extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f349627d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f349628e;

    /* renamed from: f, reason: collision with root package name */
    public String f349629f = "";

    public q(o20.h hVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new i03();
        lVar.f66575b = new j03();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getaddress";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.appdownload.t.CTRL_INDEX;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f349628e = oVarA;
        i03 i03Var = (i03) oVarA.f66620a.f66594a;
        double d16 = hVar.f316075a;
        i03Var.f401217e = d16;
        double d17 = hVar.f316076b;
        i03Var.f401216d = d17;
        i03Var.f401220h = hVar.f316077c;
        i03Var.f401218f = hVar.f316078d;
        i03Var.f401219g = hVar.f316079e;
        m2.j("MicroMsg.NetSceneGetAddress", "Latitude:%s, Longitude:%s, scene:%s, indoorswitch:%s, poiFloor:%s", Double.valueOf(d16), Double.valueOf(d17), Integer.valueOf(hVar.f316077c), Integer.valueOf(hVar.f316078d), hVar.f316079e);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f349627d = u0Var;
        return dispatch(sVar, this.f349628e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.appdownload.t.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            u0 u0Var = this.f349627d;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i18, str, this);
                return;
            }
            return;
        }
        this.f349629f = ((j03) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f402007d;
        u0 u0Var2 = this.f349627d;
        if (u0Var2 != null) {
            u0Var2.onSceneEnd(i17, i18, str, this);
        }
    }
}
