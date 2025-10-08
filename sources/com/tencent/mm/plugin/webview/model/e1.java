package com.tencent.mm.plugin.webview.model;

import java.util.LinkedList;
import wq4.tr3;
import wq4.ur3;

/* loaded from: classes.dex */
public class e1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, com.tencent.mm.plugin.webview.ui.tools.jsapi.o {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f172808d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f172809e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.webview.ui.tools.jsapi.n f172810f;

    /* renamed from: g, reason: collision with root package name */
    public final String f172811g;

    /* renamed from: h, reason: collision with root package name */
    public final int f172812h;

    public e1(com.tencent.mm.plugin.webview.ui.tools.jsapi.n nVar, String str, String str2, String str3, LinkedList linkedList, LinkedList linkedList2, String str4, String str5, String str6, String str7, int i16, String str8, int i17, int i18, int i19) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.NetSceneJSAPIPreVerify", "NetSceneJSAPIPreVerify doScene url[%s], appid[%s], [%s], [%s], [%s], [%s]", str, str3, str4, str5, str6, str7);
        if (nVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.webview.NetSceneJSAPIPreVerify", "JSVerifyEnd cb is null", null);
        }
        this.f172810f = nVar;
        this.f172811g = str;
        this.f172812h = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new tr3();
        lVar.f66575b = new ur3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/jsapi-preverify";
        lVar.f66577d = x31.g.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172808d = oVarA;
        tr3 tr3Var = (tr3) oVarA.f66620a.f66594a;
        tr3Var.f410974d = str;
        tr3Var.f410984q = str2;
        tr3Var.f410975e = str3;
        tr3Var.f410976f = linkedList;
        tr3Var.f410983p = linkedList2;
        tr3Var.f410977g = str4;
        tr3Var.f410978h = str5;
        tr3Var.f410979i = str6;
        tr3Var.f410980m = str7;
        tr3Var.f410981n = i16;
        tr3Var.f410982o = str8;
        tr3Var.f410985r = i18;
        tr3Var.f410986s = i19;
    }

    public ur3 K() {
        com.tencent.mm.modelbase.o oVar = this.f172808d;
        if (oVar == null) {
            return null;
        }
        return (ur3) oVar.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.NetSceneJSAPIPreVerify", "doScene", null);
        this.f172809e = u0Var;
        return dispatch(sVar, this.f172808d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return x31.g.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.NetSceneJSAPIPreVerify", "errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f172809e.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.jsapi.o
    public int u() {
        return this.f172812h;
    }
}
