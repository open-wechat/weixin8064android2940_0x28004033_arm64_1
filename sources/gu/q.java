package gu;

import wq4.eo5;

/* loaded from: classes12.dex */
public final class q implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public static final q f256002d = new q();

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsFlutterHelper", "hy: brandservice timeline switch: got res " + i16 + ", " + i17 + ", " + str, null);
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ServiceTimelineConfirmResp");
            eo5 eo5Var = (eo5) fVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsFlutterHelper", "hy: brandservice timeline switch: got switch " + eo5Var.f398349d, null);
            r.f256012a.c().C("ServerOpened", eo5Var.f398349d == 1);
        }
        return 0;
    }
}
