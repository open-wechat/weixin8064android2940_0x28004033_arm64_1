package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f131877d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f131878e;

    public f3(int i16, int i17, LinkedList linkedList, int i18, boolean z16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vv2.j2();
        lVar.f66575b = new vv2.k2();
        lVar.f66576c = "/cgi-bin/mmgame-bin/newgetlibgamelist";
        lVar.f66577d = 1218;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f131878e = oVarA;
        vv2.j2 j2Var = (vv2.j2) oVarA.f66620a.f66594a;
        j2Var.f386524d = i16;
        j2Var.f386525e = i17;
        j2Var.f386526f = com.tencent.mm.sdk.platformtools.k2.d();
        j2Var.f386528h = x8.c0(com.tencent.mm.sdk.platformtools.a3.f181960a);
        j2Var.f386529i = i18;
        j2Var.f386527g = linkedList;
        j2Var.f386530m = z16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f131877d = u0Var;
        return dispatch(sVar, this.f131878e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1218;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetLibGameList", "errType = " + i17 + ", errCode = " + i18, null);
        this.f131877d.onSceneEnd(i17, i18, str, this);
    }
}
