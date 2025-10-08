package com.tencent.mm.plugin.scanner.model;

import wq4.mu;
import wq4.nu;

/* loaded from: classes2.dex */
public class g0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f149545d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f149546e;

    public g0(String str, com.tencent.mm.protobuf.g gVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new mu();
        lVar.f66575b = new nu();
        lVar.f66577d = 4561;
        lVar.f66576c = "/cgi-bin/mmpay-bin/report_qrcode_scan_identify_scene";
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f149545d = oVarA;
        mu muVar = (mu) oVarA.f66620a.f66594a;
        muVar.f405161d = str;
        muVar.f405162e = gVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f149546e = u0Var;
        return dispatch(sVar, this.f149545d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4561;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneF2fQrcodeScanIdentify", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
        }
        this.f149546e.onSceneEnd(i17, i18, str, this);
    }
}
