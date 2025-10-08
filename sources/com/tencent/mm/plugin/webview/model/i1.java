package com.tencent.mm.plugin.webview.model;

import wq4.v34;
import wq4.w34;

/* loaded from: classes.dex */
public class i1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f172905d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f172906e;

    /* renamed from: f, reason: collision with root package name */
    public String f172907f;

    /* renamed from: g, reason: collision with root package name */
    public String f172908g;

    /* renamed from: h, reason: collision with root package name */
    public String f172909h;

    /* renamed from: i, reason: collision with root package name */
    public String f172910i;

    /* renamed from: m, reason: collision with root package name */
    public int f172911m;

    public i1(String str, String str2, String str3) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new v34();
        lVar.f66575b = new w34();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/mmbizjsapi_getuseropenid";
        lVar.f66577d = 1177;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172906e = oVarA;
        v34 v34Var = (v34) oVarA.f66620a.f66594a;
        v34Var.f412210d = str;
        v34Var.f412211e = str2;
        v34Var.f412212f = str3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f172905d = u0Var;
        return dispatch(sVar, this.f172906e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1177;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneMMBizGetUserOpenId", "errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            w34 w34Var = (w34) this.f172906e.f66621b.f66604a;
            this.f172907f = w34Var.f413126d;
            this.f172908g = w34Var.f413129g;
            this.f172909h = w34Var.f413128f;
            this.f172910i = w34Var.f413127e;
            this.f172911m = w34Var.f413130h;
        }
        this.f172905d.onSceneEnd(i17, i18, str, this);
    }
}
