package com.tencent.mm.booter;

import android.content.Intent;
import com.tencent.mm.booter.NotifyReceiver;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes11.dex */
public class x0 extends sg0.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f60687d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f60688e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NotifyReceiver.NotifyService f60689f;

    public x0(NotifyReceiver.NotifyService notifyService, long j16, Intent intent) {
        this.f60689f = notifyService;
        this.f60687d = j16;
        this.f60688e = intent;
    }

    @Override // sg0.t
    public void b() {
        this.f60689f.f60378n = null;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f60687d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "summerboot startupDone[%b] take[%d]ms tid[%d] post last notify task", Boolean.valueOf(rg0.j1.i().f345513a.f345603d), Long.valueOf(jCurrentTimeMillis), Long.valueOf(Thread.currentThread().getId()));
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.c(11098, 3600, Long.valueOf(jCurrentTimeMillis));
        fVar.idkeyStat(99L, 214L, 1L, false);
        x3.i(new w0(this), 500L);
    }
}
