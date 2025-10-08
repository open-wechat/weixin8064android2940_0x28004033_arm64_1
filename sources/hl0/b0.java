package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;

/* loaded from: classes11.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f263087d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f263088e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263089f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(long j16, long j17, AccProcLifeStats accProcLifeStats) {
        super(0);
        this.f263087d = j16;
        this.f263088e = j17;
        this.f263089f = accProcLifeStats;
    }

    @Override // di5.a
    public Object invoke() {
        long j16 = this.f263087d;
        if (0 <= j16 && j16 < 3600001) {
            long j17 = this.f263088e;
            if (0 <= j17 && j17 < 3600001) {
                AccProcLifeStats accProcLifeStats = this.f263089f;
                accProcLifeStats.asMutable(accProcLifeStats.getAccVoipInviteCostList()).add(new oh5.l(Long.valueOf(j16), Long.valueOf(j17)));
            }
        }
        return oh5.f0.f319900a;
    }
}
