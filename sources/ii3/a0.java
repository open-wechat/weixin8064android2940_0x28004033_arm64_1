package ii3;

import java.util.LinkedList;
import wq4.kd;
import wq4.oh5;
import wq4.r64;
import wq4.s64;

/* loaded from: classes10.dex */
public final class a0 extends com.tencent.mm.modelbase.i {
    public a0(float f16, float f17, long j16, LinkedList imageData, long j17, int i16, int i17, com.tencent.mm.protobuf.g gVar, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        j16 = (i18 & 4) != 0 ? 0L : j16;
        imageData = (i18 & 8) != 0 ? new LinkedList() : imageData;
        j17 = (i18 & 16) != 0 ? 0L : j17;
        i16 = (i18 & 32) != 0 ? 0 : i16;
        i17 = (i18 & 64) != 0 ? 10 : i17;
        gVar = (i18 & 128) != 0 ? null : gVar;
        z16 = (i18 & 256) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(imageData, "imageData");
        r64 r64Var = new r64();
        s64 s64Var = new s64();
        s64Var.setBaseResponse(new kd());
        s64Var.getBaseResponse().f403045e = new oh5();
        r64Var.f408791d = i17;
        r64Var.f408792e = f16;
        r64Var.f408793f = f17;
        r64Var.f408795h = j16;
        r64Var.f408797m = j17;
        r64Var.f408796i = i16;
        if (z16) {
            r64Var.f408798n = gVar;
        } else {
            r64Var.f408794g = imageData;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = r64Var;
        lVar.f66575b = s64Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getrecommendedmusiclist";
        lVar.f66577d = 341;
        k(lVar.a());
    }
}
