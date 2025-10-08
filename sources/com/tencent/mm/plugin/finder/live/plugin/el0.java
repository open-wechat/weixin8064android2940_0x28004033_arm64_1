package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public interface el0 {
    static /* synthetic */ kotlinx.coroutines.q2 D(el0 el0Var, th5.l lVar, kotlinx.coroutines.z0 z0Var, di5.p pVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scopeLaunch");
        }
        if ((i16 & 1) != 0) {
            lVar = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            z0Var = kotlinx.coroutines.z0.DEFAULT;
        }
        return el0Var.x(lVar, z0Var, pVar);
    }

    static /* synthetic */ kotlinx.coroutines.e1 N(el0 el0Var, th5.l lVar, kotlinx.coroutines.z0 z0Var, di5.p pVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchAsync");
        }
        if ((i16 & 1) != 0) {
            lVar = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            z0Var = kotlinx.coroutines.z0.DEFAULT;
        }
        return el0Var.o0(lVar, z0Var, pVar);
    }

    sf2.s2 X();

    kotlinx.coroutines.e1 o0(th5.l lVar, kotlinx.coroutines.z0 z0Var, di5.p pVar);

    kotlinx.coroutines.q2 x(th5.l lVar, kotlinx.coroutines.z0 z0Var, di5.p pVar);
}
