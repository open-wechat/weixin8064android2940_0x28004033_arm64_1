package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;

/* loaded from: classes11.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263119d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f263120e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AccProcLifeStats accProcLifeStats, long j16) {
        super(0);
        this.f263119d = accProcLifeStats;
        this.f263120e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        AccProcLifeStats accProcLifeStats = this.f263119d;
        accProcLifeStats.setAccMainProcStandByCount(accProcLifeStats.getAccMainProcStandByCount() + 1);
        accProcLifeStats.setAccMainProcStandbyMs(accProcLifeStats.getAccMainProcStandbyMs() + this.f263120e);
        return oh5.f0.f319900a;
    }
}
