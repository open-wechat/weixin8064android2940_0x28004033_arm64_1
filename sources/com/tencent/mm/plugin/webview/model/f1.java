package com.tencent.mm.plugin.webview.model;

import wq4.vr3;
import wq4.wr3;

/* loaded from: classes8.dex */
public class f1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, com.tencent.mm.plugin.webview.ui.tools.jsapi.o {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f172826d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f172827e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.webview.ui.tools.jsapi.n f172828f;

    /* renamed from: g, reason: collision with root package name */
    public final int f172829g;

    public f1(com.tencent.mm.plugin.webview.ui.tools.jsapi.n nVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, byte[] bArr, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.NetSceneJSAPIRealtimeVerify", "NetSceneJSAPIRealtimeVerify doScene url[%s], appid[%s], jsapiName[%s], [%s], [%s], [%s], [%s]", str, str3, str4, str5, str6, str7, str8);
        this.f172828f = nVar;
        this.f172829g = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vr3();
        lVar.f66575b = new wr3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/jsapi-realtimeverify";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.v.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172826d = oVarA;
        vr3 vr3Var = (vr3) oVarA.f66620a.f66594a;
        vr3Var.f412758d = str;
        vr3Var.f412766o = str2;
        vr3Var.f412759e = str3;
        vr3Var.f412760f = str4;
        vr3Var.f412761g = str5;
        vr3Var.f412762h = str6;
        vr3Var.f412763i = str7;
        vr3Var.f412764m = str8;
        vr3Var.f412765n = com.tencent.mm.protobuf.g.b(bArr);
        vr3Var.f412767p = i17;
    }

    public wr3 K() {
        com.tencent.mm.modelbase.o oVar = this.f172826d;
        if (oVar == null) {
            return null;
        }
        return (wr3) oVar.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.NetSceneJSAPIRealtimeVerify", "doScene", null);
        this.f172827e = u0Var;
        return dispatch(sVar, this.f172826d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.bluetooth.v.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.NetSceneJSAPIRealtimeVerify", "errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f172827e.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.jsapi.o
    public int u() {
        return this.f172829g;
    }
}
