package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;

/* loaded from: classes11.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263099d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(AccProcLifeStats accProcLifeStats) {
        super(0);
        this.f263099d = accProcLifeStats;
    }

    @Override // di5.a
    public Object invoke() {
        AccProcLifeStats accProcLifeStats = this.f263099d;
        accProcLifeStats.setAccStartsCount(accProcLifeStats.getAccStartsCount() + 1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Boolean bool = Boolean.FALSE;
        accProcLifeStats.setLastAppExpFgState(new oh5.l(bool, Long.valueOf(jCurrentTimeMillis)));
        accProcLifeStats.setLastNetworkState(new oh5.l(bool, Long.valueOf(jCurrentTimeMillis)));
        accProcLifeStats.setLastMarsState(new oh5.l(bool, Long.valueOf(jCurrentTimeMillis)));
        return oh5.f0.f319900a;
    }
}
