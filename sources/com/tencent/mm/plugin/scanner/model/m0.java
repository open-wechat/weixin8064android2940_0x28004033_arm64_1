package com.tencent.mm.plugin.scanner.model;

import tq4.lf;
import wq4.sk;
import wq4.tk;

/* loaded from: classes13.dex */
public class m0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f149663d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f149664e;

    public m0(String str, String str2, int i16, String str3, int i17, int i18, int i19, String str4) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new sk();
        lVar.f66575b = new tk();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/bizscanproductreport";
        lVar.f66577d = 1064;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f149663d = oVarA;
        sk skVar = (sk) oVarA.f66620a.f66594a;
        skVar.f409930d = lf.f366622c;
        skVar.f409931e = lf.f366621b;
        skVar.f409932f = lf.f366624e;
        skVar.f409933g = vn.q.f384897f;
        skVar.f409934h = com.tencent.mm.sdk.platformtools.k2.d();
        skVar.f409935i = i18;
        skVar.f409936m = str4;
        skVar.f409937n = str;
        skVar.f409938o = str2;
        skVar.f409939p = i16;
        skVar.f409940q = str3;
        skVar.f409941r = i17;
        skVar.f409942s = i19;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f149664e = u0Var;
        return dispatch(sVar, this.f149663d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1064;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f149664e.onSceneEnd(i17, i18, str, this);
    }
}
