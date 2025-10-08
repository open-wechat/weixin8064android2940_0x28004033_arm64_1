package com.tencent.mm.plugin.webview.model;

import wq4.jc4;
import wq4.kc4;

/* loaded from: classes4.dex */
public final class j1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f172919d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f172920e;

    public j1(int i16, String appId, String nickname, String fileId, String oriAvatarUrl, boolean z16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(nickname, "nickname");
        kotlin.jvm.internal.o.g(fileId, "fileId");
        kotlin.jvm.internal.o.g(oriAvatarUrl, "oriAvatarUrl");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new jc4();
        lVar.f66575b = new kc4();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/oauth_modavatar";
        lVar.f66577d = 29251;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f172919d = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ModAvatarReq");
        jc4 jc4Var = (jc4) fVar;
        jc4Var.f402265d = i16;
        jc4Var.f402268g = appId;
        jc4Var.f402266e = nickname;
        if (z16) {
            jc4Var.f402267f = fileId;
        }
        jc4Var.f402269h = oriAvatarUrl;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f172920e = u0Var;
        return dispatch(sVar, this.f172919d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 29251;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.u0 u0Var = this.f172920e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
