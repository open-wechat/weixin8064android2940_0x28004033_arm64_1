package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;

/* loaded from: classes11.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f263139e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f263140f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AccProcLifeStats accProcLifeStats, int i16, long j16) {
        super(0);
        this.f263138d = accProcLifeStats;
        this.f263139e = i16;
        this.f263140f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        AccProcLifeStats accProcLifeStats = this.f263138d;
        return Boolean.valueOf(accProcLifeStats.asMutable(accProcLifeStats.getAccRecycleAbortCostList()).add(new oh5.l(Integer.valueOf(this.f263139e), Long.valueOf(this.f263140f))));
    }
}
