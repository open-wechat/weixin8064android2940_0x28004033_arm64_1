package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public interface or extends gj2.c {
    static void i(or orVar, long j16, boolean z16, boolean z17, l75.a aVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: autoFlingToRefresh");
        }
        if ((i16 & 1) != 0) {
            j16 = 0;
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            z17 = false;
        }
        if ((i16 & 8) != 0) {
            aVar = null;
        }
        gz gzVar = (gz) orVar;
        if (j16 <= 0) {
            gzVar.g().M(z16, z17, aVar);
        } else {
            gzVar.g().postDelayed(new uy(gzVar, z16, z17, aVar), j16);
        }
    }
}
