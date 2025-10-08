package com.tencent.mm.ui.chatting.component;

import wq4.ga3;
import wq4.ha3;

/* loaded from: classes4.dex */
public final class re extends com.tencent.mm.modelbase.i {
    public re(String userName, String url) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(url, "url");
        oh5.g gVarA = oh5.h.a(new qe(userName, url));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = (ga3) ((oh5.n) gVarA).getValue();
        lVar.f66575b = new ha3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getopenimarchivepopupinfo";
        lVar.f66577d = 6987;
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetArchiveInfo", "onCgiBack errType:" + i16 + " errCode:" + i17 + " errMsg:" + str, null);
    }
}
