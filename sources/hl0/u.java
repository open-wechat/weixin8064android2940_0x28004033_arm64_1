package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;

/* loaded from: classes11.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f263134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263135e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(long j16, AccProcLifeStats accProcLifeStats) {
        super(0);
        this.f263134d = j16;
        this.f263135e = accProcLifeStats;
    }

    @Override // di5.a
    public Object invoke() {
        long j16 = this.f263134d;
        if (1 <= j16 && j16 < 3600001) {
            AccProcLifeStats accProcLifeStats = this.f263135e;
            long accPushStartUpAvgCostMs = (accProcLifeStats.getAccPushStartUpAvgCostMs() * accProcLifeStats.getAccPushStartUpCount()) + j16;
            accProcLifeStats.setAccPushStartUpCount(accProcLifeStats.getAccPushStartUpCount() + 1);
            accProcLifeStats.setAccPushStartUpAvgCostMs(accPushStartUpAvgCostMs / accProcLifeStats.getAccPushStartUpCount());
        }
        return oh5.f0.f319900a;
    }
}
