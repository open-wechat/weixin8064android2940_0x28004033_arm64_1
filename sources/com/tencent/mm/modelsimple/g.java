package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.aj0;
import wq4.kd;
import wq4.oh5;
import wq4.zi0;

/* loaded from: classes4.dex */
public final class g extends com.tencent.mm.modelbase.i {
    public g(com.tencent.mm.protobuf.g extDeviceId, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(extDeviceId, "extDeviceId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        zi0 zi0Var = new zi0();
        zi0Var.f416033d = extDeviceId;
        zi0Var.f416034e = i16;
        zi0Var.f416035f = i17;
        zi0Var.f416036g = i18;
        aj0 aj0Var = new aj0();
        kd kdVar = new kd();
        aj0Var.BaseResponse = kdVar;
        kdVar.f403045e = new oh5();
        lVar.f66574a = zi0Var;
        lVar.f66575b = aj0Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/extdeviceoplog";
        lVar.f66577d = 4048;
        k(lVar.a());
        m2.j("MicroMsg.CgiExtDeviceOplog", "opcode:" + zi0Var.f416035f + " setting:" + i18, null);
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.CgiExtDeviceOplog", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str, null);
    }
}
