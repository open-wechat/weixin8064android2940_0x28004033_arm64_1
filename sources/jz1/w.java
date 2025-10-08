package jz1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.l56;
import wq4.m56;

/* loaded from: classes.dex */
public class w extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f284881d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f284882e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f284883f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f284884g = false;

    public w(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new l56();
        lVar.f66575b = new m56();
        lVar.f66576c = "/cgi-bin/micromsg-bin/switchopface";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.lbs.h.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f284882e = oVarA;
        ((l56) oVarA.f66620a.f66594a).f403782d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f284881d = u0Var;
        return dispatch(sVar, this.f284882e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.lbs.h.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m56 m56Var = (m56) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f284883f = m56Var.f404684d;
        this.f284884g = m56Var.f404685e;
        m2.j("MicroMsg.NetSceneFaceSwitchOpFace", "hy: NetSceneFaceSwitchOpFace errType: %d, errCode: %d, errMsg: %s, hasBio: %b, isOpen: %b", Integer.valueOf(i17), Integer.valueOf(i18), str, Boolean.valueOf(this.f284883f), Boolean.valueOf(this.f284884g));
        u0 u0Var = this.f284881d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
