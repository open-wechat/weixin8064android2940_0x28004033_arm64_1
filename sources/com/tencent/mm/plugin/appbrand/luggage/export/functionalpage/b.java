package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.n27;
import wq4.o27;

/* loaded from: classes2.dex */
public final class b extends com.tencent.mm.modelbase.i {

    /* renamed from: m */
    public final String f80674m;

    /* renamed from: n */
    public final int f80675n;

    public b(String str, int i16, String str2, kotlin.jvm.internal.i iVar) {
        this.f80674m = str;
        this.f80675n = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        n27 n27Var = new n27();
        n27Var.f405340d = i16;
        n27Var.f405341e = str2 == null ? null : com.tencent.mm.protobuf.g.c(str2);
        n27Var.f405342f = str;
        lVar.f66574a = n27Var;
        lVar.f66575b = new o27();
        lVar.f66577d = 2889;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaruntime/updatedeeplinkinfo";
        k(lVar.a());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        m2.j("MicroMsg.CgiRuntimeUpdateDeepLinkInfo", "onCgiBack errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + ", cgiHash[" + hashCode() + ']', null);
    }

    @Override // com.tencent.mm.modelbase.i
    public ma5.g j() {
        m2.j("MicroMsg.CgiRuntimeUpdateDeepLinkInfo", "run() ticket:" + this.f80674m + " status:" + this.f80675n + ", cgiHash[" + hashCode() + ']', null);
        ma5.g gVarJ = super.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        return gVarJ;
    }
}
