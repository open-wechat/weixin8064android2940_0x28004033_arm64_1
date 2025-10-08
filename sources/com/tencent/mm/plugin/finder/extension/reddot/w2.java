package com.tencent.mm.plugin.finder.extension.reddot;

import nt0.kc;
import wq4.wr0;

/* loaded from: classes9.dex */
public final class w2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f100184d;

    public w2(c3 c3Var) {
        this.f100184d = c3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c3 c3Var = this.f100184d;
        c3Var.getClass();
        wr0 wr0Var = new wr0();
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_RED_DOT_EXPIRED_INFO_STRING_SYNC, "");
        kotlin.jvm.internal.o.d(strV);
        if (strV.length() > 0) {
            wr0Var.parseFrom(com.tencent.mm.sdk.platformtools.x8.h(strV));
        }
        ra raVarI0 = c3Var.f99624d.I0("FinderEntrance");
        StringBuilder sb6 = new StringBuilder("[checkDoSync] hasEntranceRedDot=");
        sb6.append(raVarI0 != null);
        sb6.append(" checkInfo=");
        sb6.append(c3Var.b(wr0Var));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotExpiredHandler", sb6.toString(), null);
        if (raVarI0 == null || wr0Var.getInteger(0) != 1) {
            return;
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_RED_DOT_EXPIRED_COUNT_INT_SYNC;
        int iR = r2VarD.r(y2Var, 0);
        com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_FINDER_RED_DOT_EXPIRED_LAST_TIME_LONG_SYNC;
        long jT = r2VarD2.t(y2Var2, 0L);
        if (jT <= 0) {
            jT = raVarI0.field_time;
            if (jT <= 0) {
                jT = kc.c();
            }
        }
        long jC = kc.c() - jT;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotExpiredHandler", "[checkDoSync] diffTime=" + jC + "ms checkCount=" + iR + ", checkInfo=" + c3Var.b(wr0Var), null);
        if (iR >= wr0Var.getInteger(2) || jC < wr0Var.getInteger(1) * 1000) {
            return;
        }
        c3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotExpiredHandler", "innerCheckDoSync...", null);
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).N.e(289389053, 8);
        rg0.j1.u().d().x(y2Var, Integer.valueOf(iR + 1));
        rg0.j1.u().d().x(y2Var2, Long.valueOf(kc.c()));
    }
}
