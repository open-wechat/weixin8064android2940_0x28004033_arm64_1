package com.tencent.mm.plugin.appbrand.app;

import wq4.g44;
import wq4.ve5;
import wq4.we5;

/* loaded from: classes8.dex */
public class c8 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ e65.b f70704d;

    /* renamed from: e */
    public final /* synthetic */ d8 f70705e;

    public c8(d8 d8Var, e65.b bVar) {
        this.f70705e = d8Var;
        this.f70704d = bVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        g44 g44Var;
        e65.b bVar = this.f70704d;
        String requestAppID = this.f70705e.f70714a;
        kotlin.jvm.internal.o.g(requestAppID, "requestAppID");
        com.tencent.mm.network.v0 reqResp = n1Var != null ? n1Var.getReqResp() : null;
        com.tencent.mm.modelbase.o oVar = reqResp instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp : null;
        com.tencent.mm.protobuf.f fVar = oVar != null ? oVar.f66620a.f66594a : null;
        ve5 ve5Var = fVar instanceof ve5 ? (ve5) fVar : null;
        if (kotlin.jvm.internal.o.b((ve5Var == null || (g44Var = ve5Var.f412455d) == null) ? null : g44Var.f399610d, requestAppID)) {
            rg0.j1.n().f345592b.s(1345, this);
            try {
                Object[] objArr = new Object[1];
                com.tencent.mm.network.v0 reqResp2 = n1Var != null ? n1Var.getReqResp() : null;
                com.tencent.mm.modelbase.o oVar2 = reqResp2 instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp2 : null;
                Object obj = oVar2 != null ? oVar2.f66621b.f66604a : null;
                we5 we5Var = obj instanceof we5 ? (we5) obj : null;
                if (we5Var == null) {
                    throw new IllegalArgumentException();
                }
                objArr[0] = Integer.valueOf(we5Var.f413314d);
                bVar.c(objArr);
            } catch (Exception e16) {
                bVar.a(e16);
            }
        }
    }
}
