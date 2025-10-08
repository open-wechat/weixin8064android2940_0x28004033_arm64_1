package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.mf6;
import wq4.nf6;

/* loaded from: classes4.dex */
public final class c extends com.tencent.mm.modelbase.i {
    public c(String str, int i16, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        mf6 mf6Var = new mf6();
        mf6Var.f404882d = str;
        mf6Var.f404883e = i16;
        mf6Var.f404884f = str2;
        lVar.f66574a = mf6Var;
        lVar.f66575b = new nf6();
        lVar.f66577d = 2578;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/updateruntimeqrcode";
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        m2.j("MicroMsg.CgiUpdateRuntimeQrcode", "onCgiBack errType[" + i16 + "] errCode[" + i17 + "] errMsg[" + str + ']', null);
    }

    public /* synthetic */ c(String str, int i16, String str2, int i17, kotlin.jvm.internal.i iVar) {
        this(str, i16, (i17 & 4) != 0 ? null : str2);
    }
}
