package com.tencent.mm.booter;

import android.os.Process;

/* loaded from: classes4.dex */
public final class v1 extends sg0.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f60674d;

    public v1(long j16) {
        this.f60674d = j16;
    }

    @Override // sg0.t
    public void b() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f60674d;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.NotifyReceiver", "onStartupDone startup= " + rg0.j1.i().f345513a.f345603d + ", take " + jCurrentTimeMillis + " ms, tid " + Process.myTid() + ", post notify task", null);
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.c(11098, 3600, Long.valueOf(jCurrentTimeMillis));
        fVar.idkeyStat(99L, 214L, 1L, false);
        ((rd5.t0) rd5.t0.f344539d).B(u1.f60669d);
    }
}
