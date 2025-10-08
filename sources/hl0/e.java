package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;

/* loaded from: classes11.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f263097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263098e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(long j16, AccProcLifeStats accProcLifeStats) {
        super(0);
        this.f263097d = j16;
        this.f263098e = accProcLifeStats;
    }

    @Override // di5.a
    public Object invoke() {
        long j16 = this.f263097d;
        if (j16 >= 60000) {
            AccProcLifeStats accProcLifeStats = this.f263098e;
            long accBgAvgDuringMs = (accProcLifeStats.getAccBgAvgDuringMs() * accProcLifeStats.getAccBgCount()) + j16;
            accProcLifeStats.setAccBgCount(accProcLifeStats.getAccBgCount() + 1);
            accProcLifeStats.setAccBgAvgDuringMs(accBgAvgDuringMs / accProcLifeStats.getAccBgCount());
        }
        return oh5.f0.f319900a;
    }
}
