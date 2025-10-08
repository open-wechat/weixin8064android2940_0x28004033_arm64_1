package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public final class j2 {
    public j2(kotlin.jvm.internal.i iVar) {
    }

    public final com.tencent.mm.sdk.platformtools.r4 a() {
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("remittance_recv_account_choose_setting");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return r4VarH;
    }

    public final int b() {
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WX_PAY_REMITTANCE_RECV_ACCOUNT_LAST_CHOICE_INT_SYNC, 0);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objM).intValue();
    }
}
