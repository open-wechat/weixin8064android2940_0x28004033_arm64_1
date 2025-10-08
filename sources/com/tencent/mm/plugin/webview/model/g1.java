package com.tencent.mm.plugin.webview.model;

import java.util.LinkedList;
import wq4.cr3;
import wq4.xr3;
import wq4.yr3;

/* loaded from: classes8.dex */
public class g1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, com.tencent.mm.plugin.webview.ui.tools.jsapi.o {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f172849d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f172850e;

    /* renamed from: f, reason: collision with root package name */
    public final cr3 f172851f;

    /* renamed from: g, reason: collision with root package name */
    public final int f172852g;

    public g1(cr3 cr3Var, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, com.tencent.mm.protobuf.g gVar, int i16, LinkedList linkedList, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.NetSceneJSAPISetAuth", "NetSceneJSAPISetAuth doScene url[%s], appid[%s], jsapiName[%s], [%s], [%s], [%s], [%s], [%s]", str, str3, str4, str5, str6, str7, str8, Integer.valueOf(i16));
        this.f172851f = cr3Var;
        this.f172852g = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new xr3();
        lVar.f66575b = new yr3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/jsapi-setauth";
        lVar.f66577d = 1096;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172849d = oVarA;
        xr3 xr3Var = (xr3) oVarA.f66620a.f66594a;
        xr3Var.f414579d = str;
        xr3Var.f414589q = str2;
        xr3Var.f414580e = str3;
        xr3Var.f414581f = str4;
        xr3Var.f414582g = str5;
        xr3Var.f414583h = str6;
        xr3Var.f414584i = str7;
        xr3Var.f414585m = str8;
        xr3Var.f414587o = i16;
        xr3Var.f414586n = gVar;
        xr3Var.f414588p = linkedList;
        xr3Var.f414590r = i18;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.NetSceneJSAPISetAuth", "doScene", null);
        this.f172850e = u0Var;
        return dispatch(sVar, this.f172849d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1096;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.NetSceneJSAPISetAuth", "errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f172850e.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.jsapi.o
    public int u() {
        return this.f172852g;
    }
}
