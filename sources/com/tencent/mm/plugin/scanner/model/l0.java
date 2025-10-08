package com.tencent.mm.plugin.scanner.model;

import wq4.e44;
import wq4.f44;

/* loaded from: classes4.dex */
public final class l0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f149643d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f149644e;

    /* renamed from: f, reason: collision with root package name */
    public final int f149645f;

    public l0(int i16) {
        this.f149645f = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new e44();
        lVar.f66575b = new f44();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/mmbizscan_confsync";
        lVar.f66577d = 1812;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f149644e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MMBizScanConfSyncReq");
        ((e44) fVar).f397914d = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneScanConfigSync", "scanConfigSync type: %d", Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, com.tencent.mm.modelbase.u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f149643d = callback;
        return dispatch(dispatcher, this.f149644e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1812;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneScanConfigSync", "onGYNetEnd errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f149643d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
