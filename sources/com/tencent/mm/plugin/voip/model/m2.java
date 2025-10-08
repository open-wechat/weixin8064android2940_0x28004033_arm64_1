package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.d4;
import wq4.op6;

/* loaded from: classes10.dex */
public class m2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f166701d;

    public m2(i2 i2Var) {
        this.f166701d = i2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        i2 i2Var = this.f166701d;
        if (i2Var.f166592s == null) {
            i2Var.f166593t = 0L;
            i2Var.C.d();
            return false;
        }
        if (!com.tencent.mm.app.x.INSTANCE.f51246n) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            i2 i2Var2 = this.f166701d;
            if (jCurrentTimeMillis - i2Var2.f166593t < 60000) {
                return true;
            }
            i2Var2.f166592s = null;
            i2Var2.f166593t = 0L;
            i2Var2.C.d();
            return false;
        }
        i2 i2Var3 = this.f166701d;
        op6 op6Var = i2Var3.f166592s;
        i2Var3.B(op6Var.f406720d, op6Var.f406721e, op6Var.f406726m == 0, op6Var.f406725i);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "steve:voip callin in mRepeatCheckHandler, roomid:%d, roomkey:%s, time:%d", Integer.valueOf(this.f166701d.f166592s.f406720d), Long.valueOf(this.f166701d.f166592s.f406721e), Integer.valueOf(this.f166701d.f166592s.f406722f));
        i2 i2Var4 = this.f166701d;
        i2Var4.h(i2Var4.f166592s);
        i2 i2Var5 = this.f166701d;
        i2Var5.f166592s = null;
        i2Var5.f166593t = 0L;
        i2Var5.C.d();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(500L, 5L, 1L, false);
        return false;
    }
}
