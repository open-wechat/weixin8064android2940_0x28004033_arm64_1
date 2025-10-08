package com.tencent.mm.plugin.multitask;

/* loaded from: classes9.dex */
public interface j0 extends bv4.m {
    static /* synthetic */ void Bd(j0 j0Var, String str, int i16, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeTaskInfoAndCoverImg");
        }
        if ((i17 & 4) != 0) {
            z16 = true;
        }
        ((i1) j0Var).Sa(str, i16, z16);
    }

    static /* synthetic */ void ce(j0 j0Var, int i16, String str, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendMultiTaskEvent");
        }
        if ((i18 & 2) != 0) {
            str = "";
        }
        if ((i18 & 4) != 0) {
            i17 = 0;
        }
        ((i1) j0Var).hb(i16, str, i17);
    }
}
