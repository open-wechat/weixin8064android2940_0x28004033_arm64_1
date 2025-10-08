package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;

/* loaded from: classes7.dex */
public abstract class be {
    public static boolean a(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.modelstat.b.d(i8Var, com.tencent.mm.modelstat.a.Click, cVar.f315269q, cVar.k());
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        if (i8Var.j() == null) {
            return false;
        }
        rn0.q qVarU = rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
        String strP = a0.p(cVar, i8Var);
        if (mVarI != null) {
            com.tencent.mm.ui.chatting.l5.d(cVar, qVarU, strP, mVarI, i8Var.P0(), cVar.v());
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13043, 2, qVarU.f347427g, qVarU.f347415d);
        a0.O(cVar, i8Var, 0);
        Activity activityG = cVar.g();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgMusic", "handleMusicVideoClick, content:%s", qVarU.E2);
        com.tencent.mm.ui.chatting.d6.f188462a.c(activityG, i8Var, qVarU);
        return true;
    }
}
