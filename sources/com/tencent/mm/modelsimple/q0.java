package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.qd3;
import wq4.rd3;

/* loaded from: classes2.dex */
public class q0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f67253d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f67254e;

    public q0(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qd3();
        lVar.f66575b = new rd3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getresourcecontrolinfo";
        lVar.f66577d = 725;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67253d = oVarA;
        ((qd3) oVarA.f66620a.f66594a).f408212d = i16;
        m2.j("MicroMsg.NetSceneGetResourceControlInfo", "summerupdate GetResourceControlInfo type[%d], stack[%s]", Integer.valueOf(i16), new c4());
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67254e = u0Var;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 1L, 1L, true);
        return dispatch(sVar, this.f67253d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 725;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetResourceControlInfo", "summerupdate GetResourceControlInfo onGYNetEnd netId[%d], errType[%d], errCode[%d], errMsg[%s]", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 2L, 1L, true);
        }
        this.f67254e.onSceneEnd(i17, i18, str, this);
    }
}
