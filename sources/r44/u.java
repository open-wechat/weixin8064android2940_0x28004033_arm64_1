package r44;

import bv4.n0;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusUseAffDb;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wechat.aff.status.StatusLogicCommentManager;
import gf5.k80;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.x0;
import rg0.j1;

/* loaded from: classes10.dex */
public final class u {

    /* renamed from: a */
    public static final u f342021a;

    /* renamed from: b */
    public static final r4 f342022b;

    /* renamed from: c */
    public static final boolean f342023c;

    /* renamed from: d */
    public static final boolean f342024d;

    /* renamed from: e */
    public static final oh5.g f342025e;

    /* renamed from: f */
    public static int f342026f;

    /* renamed from: g */
    public static final oh5.g f342027g;

    static {
        u uVar = new u();
        f342021a = uVar;
        f342022b = r4.G();
        f342025e = oh5.h.a(k.f342003d);
        f342027g = oh5.h.a(g.f341987d);
        boolean z16 = false;
        boolean z17 = 1 == ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ta(new RepairerConfigTextStatusUseAffDb());
        f342023c = z17;
        if (z17 && uVar.g() && uVar.f()) {
            z16 = true;
        }
        f342024d = z16;
        m2.j("MicroMsg.StatusAffDBTransfer", "init canTransferAff=" + z17 + ", canReadFromAff=" + z16 + ", thread=" + Thread.currentThread().getName(), null);
        h54.o oVar = h54.o.f259209a;
        m2.j("MicroMsg.TextStatus.StatusDBWrapper", "activate: ", null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final e1 a(u uVar, x0 x0Var, a aVar, di5.l lVar) {
        String strC = uVar.c(aVar);
        r4 r4Var = f342022b;
        m2.j("MicroMsg.StatusAffDBTransfer", "checkStartTransferJob: " + aVar.name() + ", isDone=" + r4Var.h(strC), null);
        if (r4Var.h(strC)) {
            return new kotlinx.coroutines.a0(null);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iOrdinal = aVar.ordinal() + 1;
        String strValueOf = String.valueOf(jCurrentTimeMillis);
        e1 e1VarB = kotlinx.coroutines.l.b(x0Var, null, null, new i(iOrdinal, strValueOf, lVar, null), 3, null);
        ((b3) e1VarB).N(new h(jCurrentTimeMillis, e1VarB, strC, aVar, iOrdinal, strValueOf));
        return e1VarB;
    }

    public final String b(int i16) {
        return "V7_T2_P13_TimeCost_StatusAffDBTransfer_" + i16 + '_' + j1.b().h();
    }

    public final String c(a type) {
        kotlin.jvm.internal.o.g(type, "type");
        return "V7_T2_P13_Is_Done_StatusAffDBTransfer_Job_" + j1.b().h() + '_' + type.name();
    }

    public final String d() {
        return "V7_T2_P13_StatusAffDBTransfer_StartNum_" + j1.b().h();
    }

    public final int e() {
        return ((Number) ((oh5.n) f342025e).getValue()).intValue();
    }

    public final boolean f() {
        String strC = c(a.f341964f);
        r4 r4Var = f342022b;
        boolean z16 = r4Var.h(strC) && r4Var.h(c(a.f341965g)) && r4Var.h(c(a.f341966h));
        m2.j("MicroMsg.StatusAffDBTransfer", "hasFinishTransferAffLikeCommentDB: " + z16, null);
        return z16;
    }

    public final boolean g() {
        String strC = c(a.f341962d);
        r4 r4Var = f342022b;
        boolean z16 = r4Var.h(strC) && r4Var.h(c(a.f341963e));
        m2.j("MicroMsg.StatusAffDBTransfer", "hasFinishTransferAffMainStatusDB: " + z16, null);
        return z16;
    }

    public final boolean h(b64.g gVar) {
        String str = gVar.field_LikeId;
        k80 k80VarInsertOrReplaceLikeData = StatusLogicCommentManager.getInstance().insertOrReplaceLikeData(f.f341984a.g(gVar, str == null || wk5.n0.K(str) ? b64.h.a(gVar) : ""));
        if (k80VarInsertOrReplaceLikeData == null) {
            m2.j("MicroMsg.StatusAffDBTransfer", "insertAffLike: resp null", null);
            return false;
        }
        if (k80VarInsertOrReplaceLikeData.f241563d) {
            return true;
        }
        int i16 = k80VarInsertOrReplaceLikeData.f241564e;
        boolean[] zArr = k80VarInsertOrReplaceLikeData.f241567h;
        if (i16 == -7) {
            StringBuilder sb6 = new StringBuilder("insertAffLike: db exist newer data, ");
            sb6.append(zArr[3] ? k80VarInsertOrReplaceLikeData.f241565f : "");
            m2.j("MicroMsg.StatusAffDBTransfer", sb6.toString(), null);
            return true;
        }
        StringBuilder sb7 = new StringBuilder("insertAffLike: failed ");
        sb7.append(k80VarInsertOrReplaceLikeData.f241564e);
        sb7.append(", ");
        sb7.append(zArr[3] ? k80VarInsertOrReplaceLikeData.f241565f : "");
        m2.e("MicroMsg.StatusAffDBTransfer", sb7.toString(), null);
        return false;
    }

    public final void i() {
        String str = "V7_T2_P13_StateDailyReportTime_StatusAffDBTransfer_" + j1.b().h();
        r4 r4Var = f342022b;
        if (System.currentTimeMillis() - r4Var.p(str, 0L) < 86400000) {
            m2.j("MicroMsg.StatusAffDBTransfer", "reportTransferDBStateTimely: skip", null);
            return;
        }
        boolean z16 = f342023c;
        f64.o.f226133a.l(z16 && g() && f() ? 48 : z16 ? r4Var.m(d()) >= e() ? 64 : 32 : 16, (122 & 2) != 0 ? null : null, (122 & 4) != 0 ? null : null, (122 & 8) != 0 ? null : null, (122 & 16) != 0 ? null : null, (122 & 32) != 0 ? null : null, (122 & 64) != 0 ? null : null);
        r4Var.y(str, System.currentTimeMillis());
    }
}
