package com.tencent.mm.plugin.webview.model;

import wq4.dr3;
import wq4.er3;

/* loaded from: classes8.dex */
public class d1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, com.tencent.mm.plugin.webview.ui.tools.jsapi.o {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f172787d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f172788e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.webview.ui.tools.jsapi.n f172789f;

    /* renamed from: g, reason: collision with root package name */
    public final String f172790g;

    /* renamed from: h, reason: collision with root package name */
    public final String f172791h;

    /* renamed from: i, reason: collision with root package name */
    public final int f172792i;

    public d1(com.tencent.mm.plugin.webview.ui.tools.jsapi.n nVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, byte[] bArr, int i16, String str9, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.NetSceneJSAPIAuth", "NetSceneJSAPIAuth doScene appid[%s], jsapiName[%s], [%s], [%s], [%s], [%s], [%s], [%s]", str3, str4, str5, str6, str7, str8, Integer.valueOf(i16), str9);
        this.f172789f = nVar;
        this.f172790g = str4;
        this.f172791h = str;
        this.f172792i = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new dr3();
        lVar.f66575b = new er3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/jsapi-auth";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.channels.j.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172787d = oVarA;
        dr3 dr3Var = (dr3) oVarA.f66620a.f66594a;
        dr3Var.f397542d = str;
        dr3Var.f397552q = str2;
        dr3Var.f397543e = str3;
        dr3Var.f397544f = str4;
        dr3Var.f397545g = str5;
        dr3Var.f397546h = str6;
        dr3Var.f397547i = str7;
        dr3Var.f397548m = str8;
        dr3Var.f397549n = com.tencent.mm.protobuf.g.b(bArr);
        dr3Var.f397550o = i16;
        dr3Var.f397551p = str9;
        dr3Var.f397553r = i18;
    }

    public er3 K() {
        com.tencent.mm.modelbase.o oVar = this.f172787d;
        if (oVar == null) {
            return null;
        }
        return (er3) oVar.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.NetSceneJSAPIAuth", "doScene", null);
        this.f172788e = u0Var;
        return dispatch(sVar, this.f172787d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.channels.j.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.NetSceneJSAPIAuth", "errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f172788e.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.jsapi.o
    public int u() {
        return this.f172792i;
    }
}
