package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import java.util.Map;

/* loaded from: classes11.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f263126d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263127e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(long j16, AccProcLifeStats accProcLifeStats) {
        super(0);
        this.f263126d = j16;
        this.f263127e = accProcLifeStats;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        long j16 = this.f263126d;
        if (1 <= j16 && j16 < 3600001) {
            AccProcLifeStats accProcLifeStats = this.f263127e;
            int iIntValue = ((Number) accProcLifeStats.getAccMsgNotifyCost().f319907d).intValue();
            int i17 = iIntValue + 1;
            accProcLifeStats.setAccMsgNotifyCost(new oh5.l(Integer.valueOf(i17), Long.valueOf(((((Number) accProcLifeStats.getAccMsgNotifyCost().f319908e).longValue() * iIntValue) + j16) / i17)));
            if (0 <= j16 && j16 < 1001) {
                i16 = 1;
            } else {
                if (1001 <= j16 && j16 < 5001) {
                    i16 = 2;
                } else {
                    if (5001 <= j16 && j16 < 10001) {
                        i16 = 3;
                    } else {
                        if (10001 <= j16 && j16 < 30001) {
                            i16 = 4;
                        } else {
                            if (30001 <= j16 && j16 < 60001) {
                                i16 = 5;
                            } else {
                                if (60001 <= j16 && j16 < 300001) {
                                    i16 = 6;
                                } else {
                                    if (300001 <= j16 && j16 < 600001) {
                                        i16 = 7;
                                    } else {
                                        i16 = (600001L > j16 ? 1 : (600001L == j16 ? 0 : -1)) <= 0 && (j16 > 1800001L ? 1 : (j16 == 1800001L ? 0 : -1)) < 0 ? 8 : 9;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Map mapAsMutable = accProcLifeStats.asMutable(accProcLifeStats.getAccMsgNotifyCostLevel());
            Integer numValueOf = Integer.valueOf(i16);
            Integer num = accProcLifeStats.getAccMsgNotifyCostLevel().get(Integer.valueOf(i16));
            if (num == null) {
                num = 0;
            }
            mapAsMutable.put(numValueOf, Integer.valueOf(num.intValue() + 1));
        }
        return oh5.f0.f319900a;
    }
}
