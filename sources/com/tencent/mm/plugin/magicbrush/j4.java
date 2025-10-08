package com.tencent.mm.plugin.magicbrush;

import android.os.Parcelable;

/* loaded from: classes8.dex */
public interface j4 extends bv4.m {
    static /* synthetic */ j23.t R8(j4 j4Var, String str, Parcelable parcelable, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPkgManagementImpl");
        }
        if ((i16 & 2) != 0) {
            parcelable = null;
        }
        return ((t6) j4Var).Ba(str, parcelable);
    }
}
