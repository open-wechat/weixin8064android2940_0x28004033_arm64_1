package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.x8;
import wq4.aq5;
import wq4.bq5;
import wq4.nh5;

/* loaded from: classes4.dex */
public class g1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67185d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f67186e;

    public g1(String str, String str2, int i16, nh5 nh5Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new aq5();
        lVar.f66575b = new bq5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/newsetpasswd";
        lVar.f66577d = 383;
        lVar.f66578e = 180;
        lVar.f66579f = 1000000180;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67186e = oVarA;
        aq5 aq5Var = (aq5) oVarA.f66620a.f66594a;
        aq5Var.f395009d = x8.A(str);
        aq5Var.f395010e = str2;
        aq5Var.f395012g = i16;
        aq5Var.f395011f = nh5Var;
        x8.j(yy0.j1.d(nh5Var));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67185d = u0Var;
        return dispatch(sVar, this.f67186e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 383;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f67185d.onSceneEnd(i17, i18, str, this);
    }
}
