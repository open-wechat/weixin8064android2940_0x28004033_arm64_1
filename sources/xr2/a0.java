package xr2;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;
import wq4.a4;
import wq4.lq4;
import wq4.r80;

/* loaded from: classes7.dex */
public final class a0 implements s53.w {
    public void b(int i16, lq4 lq4Var, s53.i0 option) {
        boolean zE;
        kotlin.jvm.internal.o.g(option, "option");
        l0 l0Var = (l0) bv4.n0.c(l0.class);
        l0Var.getClass();
        m2.j("MicroMsg.ForceNotifyService", "[onOpLogResult] ret:%s %s", Integer.valueOf(i16), option);
        if (option.b() != 213) {
            if (option.b() == 214) {
                com.tencent.mm.protobuf.f fVar = option.f351967j;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.DelForcePush");
                r80 r80Var = (r80) fVar;
                int i17 = r80Var.f408851e;
                if (i16 == 0) {
                    ((c0) ((e10.q) bv4.n0.c(e10.q.class))).aa(r80Var.f408850d, i17, kc.c() / 1000);
                    zr2.a aVar = zr2.a.f447209d;
                    String ForcePushId = r80Var.f408850d;
                    kotlin.jvm.internal.o.f(ForcePushId, "ForcePushId");
                    zE = aVar.e(ForcePushId);
                } else {
                    zE = false;
                }
                m2.j("MicroMsg.ForceNotifyService", "[onOpLogResult] DelForcePush id:%s ret:%s isDeleteLocal:%s", r80Var.f408850d, Integer.valueOf(i16), Boolean.valueOf(zE));
                return;
            }
            return;
        }
        com.tencent.mm.protobuf.f fVar2 = option.f351967j;
        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.AddForcePush");
        a4 a4Var = (a4) fVar2;
        m2.j("MicroMsg.ForceNotifyService", "[onOpLogResult] AddForcePush ForcePushId:%s", a4Var.f394422d);
        if (i16 != 0 || l0Var.f427254d) {
            zr2.a aVar2 = zr2.a.f447209d;
            String ForcePushId2 = a4Var.f394422d;
            kotlin.jvm.internal.o.f(ForcePushId2, "ForcePushId");
            aVar2.R0(ForcePushId2, -1);
            ((c0) ((e10.q) bv4.n0.c(e10.q.class))).aa(a4Var.f394422d, 6, kc.c() / 1000);
            return;
        }
        zr2.a aVar3 = zr2.a.f447209d;
        String ForcePushId3 = a4Var.f394422d;
        kotlin.jvm.internal.o.f(ForcePushId3, "ForcePushId");
        aVar3.R0(ForcePushId3, 1);
        ((c0) ((e10.q) bv4.n0.c(e10.q.class))).aa(a4Var.f394422d, 1, kc.c() / 1000);
    }
}
