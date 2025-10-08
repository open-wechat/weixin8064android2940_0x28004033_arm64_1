package l73;

import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.storage.i8;
import lw.f0;
import lw.k0;
import lw.m0;
import rd5.t0;
import sn0.g0;

@cv4.b
/* loaded from: classes7.dex */
public final class q extends w implements f0 {
    public void Ba(wn4.b bVar, i8 quoteMsg) {
        i8 i8VarL;
        wn4.g gVarK;
        kotlin.jvm.internal.o.g(quoteMsg, "quoteMsg");
        Long lValueOf = (bVar == null || (gVarK = bVar.k()) == null) ? null : Long.valueOf(gVarK.o());
        if (lValueOf != null) {
            lValueOf.longValue();
            String strV0 = quoteMsg.V0();
            if ((strV0 == null || strV0.length() == 0) || (i8VarL = g0.U0.l(quoteMsg.V0(), lValueOf.longValue())) == null) {
                return;
            }
            f0 f0Var = (f0) n0.c(f0.class);
            k0 k0Var = k0.f301130f;
            m0 m0Var = m0.f301148f;
            wn4.g gVarK2 = bVar.k();
            ((q) f0Var).aa(k0Var, m0Var, i8VarL, gVarK2 != null ? gVarK2.k() : null, zu4.o.d(quoteMsg), 0L, quoteMsg.P0(), quoteMsg.V0());
        }
    }

    public void aa(k0 action, m0 refOccasion, i8 quotedMsg, wn4.e eVar, long j16, long j17, long j18, String str) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(refOccasion, "refOccasion");
        kotlin.jvm.internal.o.g(quotedMsg, "quotedMsg");
        fa(action, refOccasion, quotedMsg, eVar, Integer.valueOf(zu4.o.a(quotedMsg)), j16, j17, j18, str == null ? "" : str);
    }

    public void da(k0 action, m0 refOccasion, i8 quotedMsg, wn4.e eVar, long j16, String str) {
        i8 i8VarL;
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(refOccasion, "refOccasion");
        kotlin.jvm.internal.o.g(quotedMsg, "quotedMsg");
        if ((str == null || str.length() == 0) || (i8VarL = g0.U0.l(str, j16)) == null) {
            return;
        }
        fa(action, m0.f301148f, quotedMsg, eVar, Integer.valueOf(zu4.o.a(quotedMsg)), zu4.o.d(i8VarL), zu4.o.a(i8VarL), j16, str);
    }

    public final void fa(k0 action, m0 refOccasion, i8 i8Var, wn4.e eVar, Integer num, long j16, long j17, long j18, String talkerName) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(refOccasion, "refOccasion");
        kotlin.jvm.internal.o.g(talkerName, "talkerName");
        ((t0) t0.f344539d).b(new o(action, talkerName, i8Var, num, eVar, j18, j16, j17, refOccasion), "MicroMsg.msgquote.MsgReportManager");
    }

    public void ga(k0 action, m0 refOccasion, i8 quotedMsg, wn4.e eVar, String str) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(refOccasion, "refOccasion");
        kotlin.jvm.internal.o.g(quotedMsg, "quotedMsg");
        fa(action, refOccasion, quotedMsg, eVar, Integer.valueOf(zu4.o.a(quotedMsg)), 0L, 0L, 0L, str == null ? "" : str);
    }

    public void ma(k0 action, MsgQuoteItem msgQuoteItem, Integer num, String str) {
        kotlin.jvm.internal.o.g(action, "action");
        sa(action, m0.f301148f, msgQuoteItem, str);
    }

    public void sa(k0 action, m0 refOccasion, MsgQuoteItem msgQuoteItem, String str) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(refOccasion, "refOccasion");
        if ((str == null || str.length() == 0) || msgQuoteItem == null) {
            return;
        }
        i8 i8VarL = g0.U0.l(str, msgQuoteItem.f140682e);
        fa(action, refOccasion, i8VarL, msgQuoteItem.f140692r, Integer.valueOf(i8VarL != null ? zu4.o.a(i8VarL) : 0), 0L, 0L, 0L, str);
    }

    public void ya(MsgQuoteItem msgQuoteItem, Integer num, long j16, String str) {
        sn0.f0 f0Var;
        i8 i8VarL;
        if ((str == null || str.length() == 0) || msgQuoteItem == null || (i8VarL = (f0Var = g0.U0).l(str, msgQuoteItem.f140682e)) == null) {
            return;
        }
        i8 i8VarL2 = f0Var.l(str, j16);
        fa(k0.f301130f, m0.f301148f, i8VarL, msgQuoteItem.f140692r, num, i8VarL2 != null ? zu4.o.d(i8VarL2) : 0L, i8VarL2 != null ? zu4.o.a(i8VarL2) : 0L, j16, str);
    }
}
