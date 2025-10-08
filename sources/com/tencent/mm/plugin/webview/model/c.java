package com.tencent.mm.plugin.webview.model;

/* loaded from: classes6.dex */
public final class c implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public static final c f172761a = new c();

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AISummarySearchLogic", "requestAiSearchConfig errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 0 && i17 == 0 && oVar != null && (fVar = oVar.f66621b.f66604a) != null && (fVar instanceof wq4.n0)) {
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.AISummarySearchConfigResponse");
            wq4.n0 n0Var = (wq4.n0) fVar;
            if (n0Var.f405293d == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AISummarySearchLogic", "json is null", null);
                return;
            }
            try {
                lf0.g gVar = new lf0.g(n0Var.f405293d);
                h.f172866b = gVar;
                String.valueOf(gVar);
                lf0.g gVar2 = h.f172866b;
                kotlin.jvm.internal.o.d(gVar2);
                lf0.g gVarB = gVar2.b("aiSearchConfig");
                if (gVarB != null) {
                    h.f172869e = gVarB.optString("placeholder");
                }
                lf0.g gVar3 = h.f172866b;
                kotlin.jvm.internal.o.d(gVar3);
                int iOptInt = gVar3.optInt("configType");
                a[] aVarArr = a.f172723d;
                if (iOptInt == 1) {
                    h.f172868d = n0Var.f405294e;
                    return;
                }
                a[] aVarArr2 = a.f172723d;
                if (iOptInt == 2) {
                    h.f172867c = n0Var.f405294e;
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AISummarySearchLogic", "requestAiSearchConfig config = " + iOptInt + " is invalid", null);
            } catch (lf0.f unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AISummarySearchLogic", "requestAiSearchConfig parse aiSearchConfigData fail", null);
            }
        }
    }
}
