package com.tencent.mm.plugin.appbrand.jsapi;

import wq4.bn5;

/* loaded from: classes.dex */
public final class gc implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ic f76474a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f76475b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f76476c;

    public gc(ic icVar, c0 c0Var, int i16) {
        this.f76474a = icVar;
        this.f76475b = c0Var;
        this.f76476c = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        ic icVar = this.f76474a;
        com.tencent.mm.sdk.platformtools.m2.j(icVar.f76524g, "sendRedCoverAppMsg errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        int i18 = this.f76476c;
        c0 c0Var = this.f76475b;
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e(icVar.f76524g, "send error", null);
            c0Var.a(i18, icVar.o("fail:send error"));
            return;
        }
        if ((oVar != null ? oVar.f66621b.f66604a : null) instanceof bn5) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.SendShareCoverMsgResp");
            bn5 bn5Var = (bn5) fVar;
            com.tencent.mm.sdk.platformtools.m2.j(icVar.f76524g, "send result: " + bn5Var.f395759d, null);
            if (bn5Var.f395759d == 0) {
                c0Var.a(i18, icVar.o("ok"));
            } else {
                c0Var.a(i18, icVar.o("fail:send fail"));
            }
        }
    }
}
