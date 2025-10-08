package tq4;

import com.tencent.mapsdk.internal.rv;
import wq4.oh5;

/* loaded from: classes11.dex */
public abstract class qg {
    public static wq4.jd a(og ogVar) {
        wq4.jd jdVar = new wq4.jd();
        jdVar.f402286g = ogVar.getClientVersion();
        jdVar.f402288i = ogVar.getSceneStatus();
        jdVar.f402284e = ogVar.getUin();
        com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(ogVar.getDeviceID().getBytes());
        jdVar.f402285f = gVarB;
        if (gVarB.f181696a.length >= 16) {
            gVarB.f(16);
            jdVar.f402285f = gVarB;
        }
        com.tencent.mm.protobuf.g gVarB2 = com.tencent.mm.protobuf.g.b(ogVar.getDeviceType().getBytes());
        jdVar.f402287h = gVarB2;
        if (gVarB2.f181696a.length >= 132) {
            gVarB2.f(132);
            jdVar.f402287h = gVarB2;
        }
        try {
            jdVar.f402283d = com.tencent.mm.protobuf.g.a(new String("\u0000"), rv.f32703b);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMBase", e16.getLocalizedMessage(), null);
        }
        return jdVar;
    }

    public static void b(pg pgVar, wq4.kd kdVar) {
        oh5 oh5Var = kdVar.f403045e;
        if (oh5Var != null) {
            pgVar.setErrMsg(oh5Var.f406577d);
        } else {
            pgVar.setErrMsg("");
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMBase", "ErrMsg is Null!!!!!!", null);
        }
    }
}
