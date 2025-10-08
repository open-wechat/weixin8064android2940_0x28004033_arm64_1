package com.tencent.mm.plugin.offline;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes10.dex */
public class w implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f143970d;

    public w(a0 a0Var) {
        this.f143970d = a0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        long j16;
        boolean zA = j1.a();
        a0 a0Var = this.f143970d;
        if (!zA) {
            e4 e4Var = a0Var.f143651m;
            long j17 = a0Var.f143650i;
            e4Var.c(j17, j17);
            return false;
        }
        a0Var.a(5, 5);
        e4 e4Var2 = a0Var.f143651m;
        a0Var.getClass();
        long jG = pd3.l.g();
        if (jG <= 0) {
            j16 = a0Var.f143650i;
        } else {
            m2.j("MicroMsg.OfflineTokensMgr", "OfflineTokensMgr updateInterval:" + jG, null);
            j16 = jG * 1000;
        }
        e4Var2.c(j16, j16);
        return false;
    }
}
