package com.tencent.mm.plugin.webview.model;

import com.google.android.gms.measurement.AppMeasurement;
import java.util.Map;
import wq4.i23;
import wq4.j23;

/* loaded from: classes.dex */
public class z0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f173159d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f173160e;

    public z0(String str, String str2, Map map) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new i23();
        lVar.f66575b = new j23();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/getbizjsapiredirecturl";
        lVar.f66577d = 1393;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f173160e = oVarA;
        i23 i23Var = (i23) oVarA.f66620a.f66594a;
        i23Var.f401263d = str;
        i23Var.f401268i = str2;
        i23Var.f401264e = (String) map.get("groupId");
        i23Var.f401265f = (String) map.get(AppMeasurement.Param.TIMESTAMP);
        i23Var.f401266g = (String) map.get("nonceStr");
        i23Var.f401267h = (String) map.get("signature");
        i23Var.f401269m = map.get("params").toString();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f173159d = u0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetBizJsApiRedirectUrl", "do scene", null);
        return dispatch(sVar, this.f173160e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1393;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.u0 u0Var = this.f173159d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
