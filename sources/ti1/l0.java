package ti1;

import com.tencent.mm.feature.performance.r4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes10.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f364710d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f364711e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f364712f;

    public l0(q0 q0Var, long j16, long j17) {
        this.f364710d = q0Var;
        this.f364711e = j16;
        this.f364712f = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map map = (Map) this.f364710d.f364729e.getValue();
        long j16 = this.f364711e;
        oh5.l lVar = (oh5.l) map.get(Long.valueOf(j16));
        if (lVar != null) {
            lf3.h hVar = (lf3.h) bv4.n0.c(lf3.h.class);
            long jLongValue = ((Number) lVar.f319907d).longValue();
            long jLongValue2 = ((Number) lVar.f319908e).longValue();
            ((r4) hVar).getClass();
            long j17 = jLongValue2 - jLongValue;
            long j18 = this.f364712f - jLongValue2;
            m2.j("MicroMsg.proc.FeatureService", "dispatchVoipInvite: " + j16 + ", dispatchCostMs=" + j17 + ", handleCostMs=" + j18, null);
            gl0.t0.f254212k.i().collectVoipInviteCost(j17, j18);
        }
    }
}
