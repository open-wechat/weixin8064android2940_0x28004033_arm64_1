package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import wq4.we;
import wq4.xe;

/* loaded from: classes4.dex */
public class l2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f154620d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f154621e;

    /* renamed from: f, reason: collision with root package name */
    public xe f154622f;

    /* renamed from: g, reason: collision with root package name */
    public final List f154623g;

    public l2(List list) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new we();
        lVar.f66575b = new xe();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmsnsbatchobjectdetail";
        lVar.f66577d = 5987;
        lVar.f66578e = 97;
        lVar.f66579f = 1000000097;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f154620d = oVarA;
        we weVar = (we) oVarA.f66620a.f66594a;
        this.f154623g = list;
        weVar.f413301d.addAll(list);
        weVar.f413302e = fz3.d.f234378a.o();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsBatchObjectDetail");
        this.f154621e = u0Var;
        int iDispatch = dispatch(sVar, this.f154620d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.model.NetSceneSnsBatchObjectDetail");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsBatchObjectDetail");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.model.NetSceneSnsBatchObjectDetail");
        return 5987;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsBatchObjectDetail");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsBatchDetail", "errType:%s, errCode:%s, errMsg:%s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        xe xeVar = (xe) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f154622f = xeVar;
        if (xeVar != null) {
            fz3.d.f234378a.x(xeVar.f414236e);
        }
        this.f154621e.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.model.NetSceneSnsBatchObjectDetail");
    }
}
