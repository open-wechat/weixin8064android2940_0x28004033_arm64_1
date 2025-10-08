package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;

/* loaded from: classes11.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f263130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263131e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(long j16, AccProcLifeStats accProcLifeStats) {
        super(0);
        this.f263130d = j16;
        this.f263131e = accProcLifeStats;
    }

    @Override // di5.a
    public Object invoke() {
        long j16 = this.f263130d;
        if (1 <= j16 && j16 < 3600001) {
            AccProcLifeStats accProcLifeStats = this.f263131e;
            long accNotifyDispatchAvgCostMs = (accProcLifeStats.getAccNotifyDispatchAvgCostMs() * accProcLifeStats.getAccNotifyDispatchCount()) + j16;
            accProcLifeStats.setAccNotifyDispatchCount(accProcLifeStats.getAccNotifyDispatchCount() + 1);
            accProcLifeStats.setAccNotifyDispatchAvgCostMs(accNotifyDispatchAvgCostMs / accProcLifeStats.getAccNotifyDispatchCount());
        }
        return oh5.f0.f319900a;
    }
}
