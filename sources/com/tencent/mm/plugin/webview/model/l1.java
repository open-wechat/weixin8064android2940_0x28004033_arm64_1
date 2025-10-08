package com.tencent.mm.plugin.webview.model;

import java.util.LinkedList;
import wq4.a45;
import wq4.b45;

/* loaded from: classes4.dex */
public class l1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f172937d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f172938e;

    /* renamed from: f */
    public long f172939f;

    public l1(int i16, String str, LinkedList linkedList, int i17) {
        this(i16, str, linkedList, i17, null, false);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f172939f = System.currentTimeMillis();
        this.f172938e = u0Var;
        return dispatch(sVar, this.f172937d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1137;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f172938e.onSceneEnd(i17, i18, str, this);
        vk4.b.INSTANCE.b(4, (int) (System.currentTimeMillis() - this.f172939f), i18);
    }

    public l1(int i16, String str, LinkedList linkedList, int i17, com.tencent.mm.protobuf.g gVar, boolean z16) {
        this.f172939f = 0L;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new a45();
        lVar.f66575b = new b45();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/qrconnect_authorize_confirm";
        lVar.f66577d = 1137;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172937d = oVarA;
        a45 a45Var = (a45) oVarA.f66620a.f66594a;
        a45Var.f394428e = i16;
        a45Var.f394427d = str;
        a45Var.f394429f = linkedList;
        a45Var.f394430g = i17;
        a45Var.f394431h = gVar;
        a45Var.f394432i = z16;
    }
}
