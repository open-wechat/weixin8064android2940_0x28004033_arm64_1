package xm2;

import wq4.q04;

/* loaded from: classes2.dex */
public interface pa {
    static /* synthetic */ void e(pa paVar, q04 q04Var, int i16, int i17, b74.q qVar, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPlayProgress");
        }
        if ((i18 & 8) != 0) {
            qVar = null;
        }
        paVar.y(q04Var, i16, i17, qVar);
    }

    static /* synthetic */ void f(pa paVar, q04 q04Var, b74.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPause");
        }
        if ((i16 & 2) != 0) {
            aVar = null;
        }
        paVar.G(q04Var, aVar);
    }

    static /* synthetic */ void l(pa paVar, q04 q04Var, ha haVar, int i16, b74.d dVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onBeforePlay");
        }
        if ((i17 & 8) != 0) {
            dVar = null;
        }
        paVar.g(q04Var, haVar, i16, dVar);
    }

    static /* synthetic */ void v(pa paVar, ha haVar, b74.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onStopPlay");
        }
        if ((i16 & 2) != 0) {
            aVar = null;
        }
        paVar.A(haVar, aVar);
    }

    void A(ha haVar, b74.a aVar);

    void C(q04 q04Var, long j16);

    void E(q04 q04Var);

    void G(q04 q04Var, b74.a aVar);

    void H(q04 q04Var, long j16, aq2.a aVar);

    void b(float f16);

    void d(q04 q04Var);

    void g(q04 q04Var, ha haVar, int i16, b74.d dVar);

    void j(q04 q04Var, b74.s sVar);

    void p(q04 q04Var, ha haVar, int i16);

    void s(q04 q04Var, long j16, long j17);

    void t(q04 q04Var, ha haVar, int i16);

    default void u(long j16, long j17, int i16, int i17, long j18, int i18, float f16, String specFormat) {
        kotlin.jvm.internal.o.g(specFormat, "specFormat");
    }

    void x(q04 q04Var);

    void y(q04 q04Var, int i16, int i17, b74.q qVar);
}
