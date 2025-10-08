package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;

/* loaded from: classes11.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263100d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f263101e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AccProcLifeStats accProcLifeStats, long j16) {
        super(0);
        this.f263100d = accProcLifeStats;
        this.f263101e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        AccProcLifeStats accProcLifeStats = this.f263100d;
        long accCheckAliveCount = accProcLifeStats.getAccCheckAliveCount();
        long j16 = this.f263101e;
        if (accCheckAliveCount < j16) {
            accProcLifeStats.setAccCheckAliveCount(j16);
        }
        return oh5.f0.f319900a;
    }
}
