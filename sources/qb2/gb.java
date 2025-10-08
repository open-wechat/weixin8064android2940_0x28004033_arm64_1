package qb2;

import wq4.jp1;

/* loaded from: classes3.dex */
public final class gb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final gb f334397d = new gb();

    public gb() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        tb2.e eVar = tb2.e.f363001m;
        if (eVar != null) {
            zd2.x0 x0Var = (zd2.x0) eVar.a(zd2.x0.class);
            StringBuilder sb6 = new StringBuilder("heartBeatGuard it.isLiveStarted():");
            sb6.append(((zd2.v0) x0Var.business(zd2.v0.class)).W4());
            sb6.append(" heartbeatGuardEnable:");
            sb6.append(z6.f335187a > 0);
            sb6.append(" liveId:");
            jp1 jp1Var = x0Var.f444317q;
            sb6.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
            sb6.append(" HEART_BEAT_GUARD_INTERVAL:");
            sb6.append(z6.f335187a);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGuard", sb6.toString(), null);
            if (z6.f335187a > 0) {
                if (((zd2.v0) x0Var.business(zd2.v0.class)).W4()) {
                    jp1 jp1Var2 = x0Var.f444317q;
                    ma maVar = new ma(jp1Var2 != null ? jp1Var2.getLong(0) : 0L);
                    de5.c cVar = z6.f335188b;
                    if (cVar != null) {
                        cVar.cancel(false);
                    }
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    long j16 = z6.f335187a;
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    z6.f335188b = t0Var.z(maVar, j16, false);
                } else {
                    de5.c cVar2 = z6.f335188b;
                    if (cVar2 != null) {
                        cVar2.cancel(false);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
