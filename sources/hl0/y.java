package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import java.util.Map;

/* loaded from: classes11.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263143d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f263144e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AccProcLifeStats accProcLifeStats, int i16) {
        super(0);
        this.f263143d = accProcLifeStats;
        this.f263144e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        AccProcLifeStats accProcLifeStats = this.f263143d;
        accProcLifeStats.setAccDeadCount(accProcLifeStats.getAccDeadCount() + 1);
        int i16 = this.f263144e;
        if (i16 == 1) {
            accProcLifeStats.setAccContinuousRecycleCount(accProcLifeStats.getAccContinuousRecycleCount() + 1);
        }
        Map mapAsMutable = accProcLifeStats.asMutable(accProcLifeStats.getAccRecycleGroup());
        Integer numValueOf = Integer.valueOf(i16);
        Long l16 = accProcLifeStats.getAccRecycleGroup().get(Integer.valueOf(i16));
        if (l16 == null) {
            l16 = 0L;
        }
        mapAsMutable.put(numValueOf, Long.valueOf(l16.longValue() + 1));
        return oh5.f0.f319900a;
    }
}
