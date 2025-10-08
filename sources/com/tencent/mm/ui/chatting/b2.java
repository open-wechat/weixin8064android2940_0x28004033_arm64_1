package com.tencent.mm.ui.chatting;

import com.tencent.mm.autogen.events.WalletQueryHbStatusEvent;

/* loaded from: classes7.dex */
public final class b2 {

    /* renamed from: a */
    public static final b2 f186848a = new b2();

    public final void a(nx4.c cVar, boolean z16, com.tencent.mm.ui.chatting.viewitems.f4 f4Var, String str, String str2, rn0.q qVar, WalletQueryHbStatusEvent walletQueryHbStatusEvent, kotlinx.coroutines.x0 x0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtilNew", "[doSetExclusiveHongBaoStyle] start", null);
        if (x0Var != null) {
            if ((f4Var != null ? f4Var.f190982c : null) != null) {
                if ((f4Var != null ? f4Var.f190983d : null) != null && cVar != null) {
                    kotlinx.coroutines.l.d(x0Var, null, null, new a2(f4Var, x0Var, str, qVar, cVar, walletQueryHbStatusEvent, z16, null), 3, null);
                    return;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.C2CAppMsgUtilNew", "[doSetExclusiveHongBaoStyle] downloadScope == null || c2cMsgHolder?.c2cTitleTv == null || c2cMsgHolder?.c2cDescTv == null|| ui == null", null);
    }

    public final boolean b(int i16, int i17, rn0.q qVar) {
        rn0.c cVar = qVar != null ? (rn0.c) qVar.x(rn0.c.class) : null;
        if (cVar == null) {
            return false;
        }
        if (i16 == 3 && !com.tencent.mm.sdk.platformtools.x8.K0(cVar.f347228n)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtilNew", "[isExclusiveHongBaoMsg] true: 1+n times", null);
            return true;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(cVar.f347228n)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtilNew", "[isExclusiveHongBaoMsg] false", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.C2CAppMsgUtilNew", "[isExclusiveHongBaoMsg] true: 1 times", null);
        return true;
    }
}
