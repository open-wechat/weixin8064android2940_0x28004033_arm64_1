package ld2;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.on;

/* loaded from: classes3.dex */
public interface i {
    static /* synthetic */ boolean a(i iVar, View view, int i16, j jVar, qb2.g gVar, int i17, boolean z16, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: instantCallback");
        }
        if ((i18 & 32) != 0) {
            z16 = false;
        }
        return ((on) iVar).d(view, i16, jVar, gVar, i17, z16);
    }

    static /* synthetic */ boolean b(i iVar, View view, int i16, int i17, j jVar, qb2.g gVar, boolean z16, boolean z17, int i18, Object obj) {
        if (obj == null) {
            return ((on) iVar).c(view, i16, i17, jVar, gVar, (i18 & 32) != 0 ? false : z16, (i18 & 64) != 0 ? false : z17);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: batchCallback");
    }
}
