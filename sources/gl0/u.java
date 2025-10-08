package gl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;

/* loaded from: classes11.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u f254229d = new u();

    public u() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        AccProcLifeStats accProcLifeStatsB = hl0.f0.b(com.tencent.mm.app.z.f51272c);
        return accProcLifeStatsB == null ? new AccProcLifeStats() : accProcLifeStatsB;
    }
}
