package n73;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;

/* loaded from: classes14.dex */
public class j implements u0 {

    /* renamed from: d */
    public final /* synthetic */ f f309288d;

    /* renamed from: e */
    public final /* synthetic */ k f309289e;

    public j(k kVar, f fVar) {
        this.f309289e = kVar;
        this.f309288d = fVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n8.e().s(222, this);
        k kVar = this.f309289e;
        f fVar = this.f309288d;
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.MsgSynchronizeServer", "msgSynchronize appmsg.  errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            kVar.a();
            if (fVar.f309262a.equals("afterLogin")) {
                g0.INSTANCE.idkeyStat(466L, 3L, 1L, false);
            } else if (fVar.f309262a.equals("afterSleep")) {
                g0.INSTANCE.idkeyStat(466L, 18L, 1L, false);
            } else if (fVar.f309262a.equals("getMore")) {
                g0.INSTANCE.idkeyStat(466L, 34L, 1L, false);
            }
            b.b(0L, 0L, 0L, 0L, 2, kVar.f309292b, fVar.f309262a);
            return;
        }
        m2.j("MicroMsg.MsgSynchronizeServer", "msgSynchronize success. ", null);
        zf1.l.l(l.b());
        zf1.l.l(l.c());
        kVar.f309295e = false;
        long j16 = kVar.f309293c;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        if (fVar.f309262a.equals("afterLogin")) {
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(466L, 1L, 1L, false);
            g0Var.idkeyStat(466L, 5L, fVar.f309266e, false);
            g0Var.idkeyStat(466L, 7L, jCurrentTimeMillis, false);
            g0Var.idkeyStat(466L, 11L, fVar.f309265d, false);
            g0Var.idkeyStat(466L, 12L, fVar.f309264c, false);
        } else if (fVar.f309262a.equals("afterSleep")) {
            g0 g0Var2 = g0.INSTANCE;
            g0Var2.idkeyStat(466L, 16L, 1L, false);
            g0Var2.idkeyStat(466L, 20L, fVar.f309266e, false);
            g0Var2.idkeyStat(466L, 22L, jCurrentTimeMillis, false);
            g0Var2.idkeyStat(466L, 26L, fVar.f309265d, false);
            g0Var2.idkeyStat(466L, 27L, fVar.f309264c, false);
        } else if (fVar.f309262a.equals("getMore")) {
            g0 g0Var3 = g0.INSTANCE;
            g0Var3.idkeyStat(466L, 32L, 1L, false);
            g0Var3.idkeyStat(466L, 36L, fVar.f309266e, false);
            g0Var3.idkeyStat(466L, 38L, jCurrentTimeMillis, false);
            g0Var3.idkeyStat(466L, 42L, fVar.f309265d, false);
            g0Var3.idkeyStat(466L, 43L, fVar.f309264c, false);
        }
        b.b(fVar.f309266e, jCurrentTimeMillis, fVar.f309265d, fVar.f309264c, 0, kVar.f309292b, fVar.f309262a);
    }
}
