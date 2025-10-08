package hs;

import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public interface y extends bv4.m {
    static /* synthetic */ void sf(y yVar, i8 i8Var, com.tencent.mm.pluginsdk.model.app.d dVar, int i16, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setFileMsgStatus");
        }
        if ((i17 & 2) != 0) {
            dVar = null;
        }
        if ((i17 & 8) != 0) {
            z16 = true;
        }
        ((gs.e) yVar).Ma(i8Var, dVar, i16, z16);
    }
}
