package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes11.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f263085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263086e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(long j16, AccProcLifeStats accProcLifeStats) {
        super(0);
        this.f263085d = j16;
        this.f263086e = accProcLifeStats;
    }

    @Override // di5.a
    public Object invoke() {
        long j16 = this.f263085d;
        if (1 <= j16 && j16 < 60001) {
            AccProcLifeStats accProcLifeStats = this.f263086e;
            accProcLifeStats.asMutable(accProcLifeStats.getAccKernelStartUpCostList()).add(Long.valueOf(j16));
            r4.G().putLong("battery-accproclife-kernel-startup-last-ms", System.currentTimeMillis());
        }
        return oh5.f0.f319900a;
    }
}
