package com.tencent.mm.feature.performance;

import android.content.Intent;
import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes11.dex */
public final class r3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f63708d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f63709e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f63710f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Intent f63711g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f63712h;

    public r3(long j16, long j17, long j18, Intent intent, String str) {
        this.f63708d = j16;
        this.f63709e = j17;
        this.f63710f = j18;
        this.f63711g = intent;
        this.f63712h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gl0.t tVar = gl0.t0.f254211j;
        AccProcLifeStats accProcLifeStatsI = gl0.t0.f254212k.i();
        long j16 = this.f63708d;
        accProcLifeStatsI.collectNotifyDispatchCost(j16);
        boolean z16 = false;
        if (1 <= j16 && j16 < 60001) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        long j17 = j16 / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        StringBuilder sb6 = new StringBuilder("longPushNotifyDispatch costMs: ");
        sb6.append(this.f63709e);
        sb6.append(" - ");
        sb6.append(this.f63710f);
        sb6.append(" = ");
        sb6.append(j17);
        sb6.append("min, ");
        com.tencent.mm.booter.t2 t2Var = com.tencent.mm.booter.t2.f60664a;
        Intent intent = this.f63711g;
        kotlin.jvm.internal.o.g(intent, "intent");
        sb6.append(com.tencent.mm.booter.u2.a(intent));
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.FeatureService", sb6.toString(), null);
        zn.a.a(1, "longPushNotifyDispatch", null, null, String.valueOf(j17), String.valueOf(intent.getLongExtra("notfiy_sync_num", 0L)), this.f63712h, intent.getStringExtra("notify_from"));
    }
}
