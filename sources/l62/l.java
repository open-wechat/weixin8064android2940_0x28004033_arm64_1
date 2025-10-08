package l62;

import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.n;
import wq4.dy3;
import wq4.u52;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a */
    public static final l f296163a = new l();

    public static dy3 b(l lVar, long j16, u52 u52Var, int i16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            i16 = 1;
        }
        dd2.c cVar = (dd2.c) lVar.c();
        if (!cVar.f210244f) {
            cVar.G0();
        }
        dd2.b bVar = (dd2.b) cVar.f210245g.get(Long.valueOf(j16));
        int i18 = bVar != null ? bVar.f210240c : -1;
        m2.j("FinderLiveChargeInfoStorage", "selectReplayChargeInfo liveId:" + j16 + ",time:" + i18 + ",cache size:" + cVar.f210245g.size(), null);
        c cVar2 = c.f296145a;
        int iJ = ((Boolean) ((n) c.f296146b).getValue()).booleanValue() ? 180 : qd2.a.f335566a.j(u52Var, i16);
        dy3 dy3Var = new dy3();
        dy3Var.set(0, Integer.valueOf(i16));
        int i19 = iJ - i18;
        if (i19 < 0) {
            i19 = 0;
        }
        dy3Var.set(1, Integer.valueOf(i19));
        dy3Var.set(2, Integer.valueOf(iJ));
        dy3Var.set(3, 0);
        l lVar2 = f296163a;
        dy3Var.set(4, Boolean.valueOf(lVar2.c().x0(j16)));
        dy3Var.set(5, Boolean.valueOf(lVar2.c().O0(j16)));
        return dy3Var;
    }

    public final dy3 a(long j16, u52 u52Var) {
        l lVar = f296163a;
        if (u52Var == null) {
            dy3 dy3Var = new dy3();
            dy3Var.set(0, 1);
            dy3Var.set(1, 0);
            dy3Var.set(2, 0);
            dy3Var.set(3, 0);
            dy3Var.set(4, Boolean.valueOf(lVar.c().x0(j16)));
            dy3Var.set(5, Boolean.valueOf(lVar.c().O0(j16)));
            return dy3Var;
        }
        qd2.a aVar = qd2.a.f335566a;
        int i16 = u52Var.getInteger(3) > 0 ? 2 : 1;
        int iJ = aVar.j(u52Var, i16);
        if (i16 != 1) {
            dy3 dy3Var2 = new dy3();
            dy3Var2.set(0, Integer.valueOf(i16));
            dy3Var2.set(1, Integer.valueOf(iJ));
            dy3Var2.set(2, Integer.valueOf(iJ));
            dy3Var2.set(3, Integer.valueOf(u52Var.getInteger(3)));
            dy3Var2.set(4, Boolean.valueOf(lVar.c().x0(j16)));
            dy3Var2.set(5, Boolean.valueOf(lVar.c().O0(j16)));
            return dy3Var2;
        }
        dd2.c cVar = (dd2.c) lVar.c();
        if (!cVar.f210244f) {
            cVar.G0();
        }
        m2.j("FinderLiveChargeInfoStorage", "selectLiveChargeInfo " + cVar.f210245g.get(Long.valueOf(j16)), null);
        dd2.b bVar = (dd2.b) cVar.f210245g.get(Long.valueOf(j16));
        int i17 = bVar != null ? bVar.f210239b : 0;
        dy3 dy3Var3 = new dy3();
        dy3Var3.set(0, Integer.valueOf(i16));
        int i18 = iJ - i17;
        dy3Var3.set(1, Integer.valueOf(i18 >= 0 ? i18 : 0));
        dy3Var3.set(2, Integer.valueOf(iJ));
        dy3Var3.set(3, 0);
        dy3Var3.set(4, Boolean.valueOf(lVar.c().x0(j16)));
        dy3Var3.set(5, Boolean.valueOf(lVar.c().O0(j16)));
        return dy3Var3;
    }

    public final y52.b c() {
        return ((v4) n0.c(v4.class)).Vc();
    }
}
