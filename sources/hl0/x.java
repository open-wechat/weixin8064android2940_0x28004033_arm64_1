package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;

/* loaded from: classes11.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f263141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263142e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(long j16, AccProcLifeStats accProcLifeStats) {
        super(0);
        this.f263141d = j16;
        this.f263142e = accProcLifeStats;
    }

    @Override // di5.a
    public Object invoke() {
        long j16 = this.f263141d;
        if (j16 > 0) {
            AccProcLifeStats accProcLifeStats = this.f263142e;
            accProcLifeStats.asMutable(accProcLifeStats.getAccRecycleCostList()).add(Long.valueOf(j16));
        }
        return oh5.f0.f319900a;
    }
}
