package iu1;

import wq4.ur0;
import wq4.vr0;

/* loaded from: classes2.dex */
public final class g extends com.tencent.mm.modelbase.i {
    public g(int i16, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        gVar2 = (i19 & 4) != 0 ? null : gVar2;
        i17 = (i19 & 8) != 0 ? 5 : i17;
        i18 = (i19 & 16) != 0 ? 0 : i18;
        ur0 ur0Var = new ur0();
        ur0Var.set(7, Integer.valueOf(i16));
        ur0Var.set(3, Integer.valueOf(i17));
        ur0Var.set(4, Integer.valueOf(i18));
        ur0Var.set(5, gVar);
        ur0Var.set(6, gVar2);
        ur0Var.set(8, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ur0Var;
        lVar.f66577d = 4239;
        lVar.f66575b = new vr0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findercatelogstream";
        k(lVar.a());
    }
}
