package com.tencent.mm.pluginsdk.model;

import wq4.t35;
import wq4.u35;

/* loaded from: classes2.dex */
public final class z2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f179210d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f179211e;

    public z2(String postId) {
        kotlin.jvm.internal.o.g(postId, "postId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 11878;
        lVar.f66576c = "/cgi-bin/micromsg-bin/qqbrowserreport";
        lVar.f66574a = new t35();
        lVar.f66575b = new u35();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f179211e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.QQBrowserReportReq");
        String str = "stat?urlid=45&oaid=" + vn.w0.n() + "&posid=" + postId;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQQBrowserReport", "reportString:" + str + ' ', null);
        ((t35) fVar).f410441d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, com.tencent.mm.modelbase.u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f179210d = callback;
        return dispatch(dispatcher, this.f179211e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 11878;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 rr5, byte[] bArr) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQQBrowserReport", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f179211e.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.QQBrowserReportResp");
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f179210d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
