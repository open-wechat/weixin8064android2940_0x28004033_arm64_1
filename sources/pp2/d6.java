package pp2;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public interface d6 extends bv4.m {
    static void Mg(d6 d6Var, long j16, String str, int i16, int i17, int i18, int i19, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordPreloadFeed");
        }
        if ((i19 & 16) != 0) {
            i18 = 0;
        }
        int i26 = i18;
        com.tencent.mm.plugin.finder.service.m2 m2Var = (com.tencent.mm.plugin.finder.service.m2) d6Var;
        m2Var.getClass();
        if (j16 != 0) {
            ah0.v.T(0L, new com.tencent.mm.plugin.finder.service.j2(i16, j16, m2Var, i26, i17));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("FinderFeedDetailService", "recordPreloadFeed commentScene:" + i16 + " return for 0.", null);
    }

    static void lf(d6 d6Var, String exportId, String str, int i16, int i17, int i18, int i19, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordPreloadFeed");
        }
        if ((i19 & 16) != 0) {
            i18 = 0;
        }
        int i26 = i18;
        com.tencent.mm.plugin.finder.service.m2 m2Var = (com.tencent.mm.plugin.finder.service.m2) d6Var;
        m2Var.getClass();
        kotlin.jvm.internal.o.g(exportId, "exportId");
        if (!TextUtils.isEmpty(exportId)) {
            ah0.v.T(0L, new com.tencent.mm.plugin.finder.service.l2(i16, exportId, m2Var, str, i26, i17));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("FinderFeedDetailService", "recordPreloadFeed commentScene:" + i16 + " return for " + exportId + '.', null);
    }
}
