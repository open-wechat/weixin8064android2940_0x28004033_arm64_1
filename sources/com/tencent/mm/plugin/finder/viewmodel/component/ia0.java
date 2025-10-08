package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public interface ia0 extends d05.c {
    static /* synthetic */ void I1(ia0 ia0Var, ViewGroup viewGroup, int i16, oe2.s4 s4Var, boolean z16, di5.l lVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOrCreate");
        }
        if ((i17 & 8) != 0) {
            z16 = false;
        }
        ((FinderVideoRecycler) ia0Var).I3(viewGroup, i16, s4Var, z16, lVar);
    }

    static void g0(ia0 ia0Var, boolean z16, Context context, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAttachVideoMute");
        }
        if ((i16 & 2) != 0) {
            context = null;
        }
        FinderVideoRecycler finderVideoRecycler = (FinderVideoRecycler) ia0Var;
        finderVideoRecycler.getClass();
        ah0.v.V(new o90(finderVideoRecycler, context, z16));
    }

    static /* synthetic */ void h0(ia0 ia0Var, ViewGroup viewGroup, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pauseAndRecycle");
        }
        if ((i16 & 4) != 0) {
            z17 = false;
        }
        ((FinderVideoRecycler) ia0Var).O3(viewGroup, z16, z17);
    }
}
