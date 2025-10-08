package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.o24;
import wq4.p24;

/* loaded from: classes4.dex */
public class n1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, p90.i {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67239d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f67240e;

    public n1(int i16, int i17, int i18, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new o24();
        lVar.f66575b = new p24();
        lVar.f66576c = "/cgi-bin/micromsg-bin/logoutwebwx";
        lVar.f66577d = 281;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67240e = oVarA;
        o24 o24Var = (o24) oVarA.f66620a.f66594a;
        o24Var.f406188d = i16;
        o24Var.f406189e = i17;
        o24Var.f406190f = i18;
        o24Var.f406191g = str;
        m2.j("MicroMsg.NetSceneWebWXLogout", "OpCode:%s, targetDeviceType:%s, targetClientVersion:%s uuid:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67239d = u0Var;
        return dispatch(sVar, this.f67240e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 281;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.u0 u0Var = this.f67239d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
