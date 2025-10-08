package com.tencent.mm.plugin.multitask;

import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes9.dex */
public interface l0 extends bv4.m {
    public static final /* synthetic */ int B0 = 0;

    static void T6(l0 l0Var, String str, int i16, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeTaskInfoAndCoverImg");
        }
        if ((i17 & 4) != 0) {
            z16 = true;
        }
        ((p1) l0Var).getClass();
        ((i1) ((j0) bv4.n0.c(j0.class))).Sa(str, i16, z16);
    }

    static /* synthetic */ void ec(l0 l0Var, int i16, String str, int i17, String PROCESS_MAIN, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMultiTaskEvent");
        }
        if ((i18 & 2) != 0) {
            str = "";
        }
        if ((i18 & 4) != 0) {
            i17 = 0;
        }
        if ((i18 & 8) != 0) {
            PROCESS_MAIN = z9.f182649a;
            kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        }
        ((p1) l0Var).Ba(i16, str, i17, PROCESS_MAIN);
    }
}
