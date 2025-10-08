package com.tencent.mm.plugin.ringtone.uic;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class u1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f149163d;

    public u1(x1 x1Var) {
        this.f149163d = x1Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        xl3.e eVar = (xl3.e) obj;
        int i16 = eVar.f424709b;
        if (i16 != 1) {
            if (i16 == 2) {
                ((rd5.t0) rd5.t0.f344539d).B(new s1(eVar, this.f149163d));
            } else if (i16 == 3 && eVar.f424708a == nt0.w1.s().hashCode()) {
                ((rd5.t0) rd5.t0.f344539d).B(new t1(this.f149163d));
                if (im3.a.f271064b) {
                    iv0.m.g();
                    ((da3.j1) ((jv0.i) bv4.n0.c(jv0.i.class))).getClass();
                    iv0.r rVarB = iv0.m.b();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicFloatBallService", "resumeMusicFloatBall %s", rVarB);
                    if ((rVarB == null || rVarB.N) ? false : true) {
                        rVarB.N = true;
                        iv0.m.k(rVarB);
                    }
                    da3.q0.d(rVarB);
                }
                im3.a.f271064b = false;
            }
        } else if (eVar.f424708a != nt0.w1.s().hashCode()) {
            ((rd5.t0) rd5.t0.f344539d).B(new r1(this.f149163d));
        }
        return oh5.f0.f319900a;
    }
}
