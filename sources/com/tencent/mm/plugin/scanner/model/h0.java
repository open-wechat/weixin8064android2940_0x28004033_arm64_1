package com.tencent.mm.plugin.scanner.model;

import java.util.LinkedList;
import wq4.ij;
import wq4.jj;

/* loaded from: classes4.dex */
public class h0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f149557d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f149558e;

    public h0(String str, LinkedList linkedList, int i16, String str2, double d16, double d17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ij();
        lVar.f66575b = new jj();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/usrmsg/bizscangetactioninfo";
        lVar.f66577d = 1068;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f149558e = oVarA;
        ij ijVar = (ij) oVarA.f66620a.f66594a;
        ijVar.f401632d = str;
        ijVar.f401634f = i16;
        ijVar.f401635g = str2;
        ijVar.f401633e = linkedList;
        ijVar.f401637i = d17;
        ijVar.f401636h = d16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f149557d = u0Var;
        return dispatch(sVar, this.f149558e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1068;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetActionInfo", "onGYNetEnd errtype:" + i17 + " errcode:" + i18 + " errMsg:" + str, null);
        this.f149557d.onSceneEnd(i17, i18, str, this);
    }
}
