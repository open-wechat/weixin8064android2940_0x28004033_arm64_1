package com.tencent.mm.plugin.setting.ui.setting;

import wq4.pw2;

/* loaded from: classes9.dex */
public final class q4 {
    public q4(kotlin.jvm.internal.i iVar) {
    }

    public final void a(boolean z16) {
        Object objL = rg0.j1.u().d().l(147457, null);
        Long l16 = objL instanceof Long ? (Long) objL : null;
        long jLongValue = l16 != null ? l16.longValue() : 0L;
        ((el4.n) ((fl4.v) bv4.n0.c(fl4.v.class))).ma("labs_browse", z16);
        long j16 = z16 ? jLongValue & (-67108865) : jLongValue | 67108864;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.r4.I("com.tencent.xin.newLife.internalKV." + new rj.v(rg0.j1.b().h()), 2, null).x("newlife_jump_top_story_show_time", 0);
        }
        rg0.j1.u().d().w(147457, Long.valueOf(j16));
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 56;
        pw2Var.f407715e = z16 ? 1 : 0;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingManageFindMoreDetailUI", "switch  " + pw2Var.f407714d + ' ' + pw2Var.f407715e, null);
    }
}
