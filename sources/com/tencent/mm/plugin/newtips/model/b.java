package com.tencent.mm.plugin.newtips.model;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.o35;
import wq4.p35;

/* loaded from: classes4.dex */
public class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f143532d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f143533e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f143534f = false;

    /* renamed from: g, reason: collision with root package name */
    public final int f143535g;

    public b(int i16, int i17, String str) {
        this.f143535g = 0;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new o35();
        lVar.f66575b = new p35();
        lVar.f66576c = "/cgi-bin/micromsg-bin/pushnewtips";
        lVar.f66577d = 597;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f143533e = oVarA;
        o35 o35Var = (o35) oVarA.f66620a.f66594a;
        o35Var.f406226d = i16;
        o35Var.f406227e = i17;
        o35Var.f406228f = str;
        this.f143535g = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f143532d = u0Var;
        return dispatch(sVar, this.f143533e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 597;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            this.f143534f = ((p35) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f407031d;
            this.f143532d.onSceneEnd(i17, i18, str, this);
            return;
        }
        m2.e("MicroMsg.NetScenePushCompatNewTips", "errType:" + i17 + " errCode:" + i18, null);
        this.f143532d.onSceneEnd(i17, i18, str, this);
    }
}
