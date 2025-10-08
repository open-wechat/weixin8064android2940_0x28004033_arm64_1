package cj2;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hq2;
import wq4.nk2;

/* loaded from: classes2.dex */
public final class a0 {
    public a0(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(ra ctrlInfo, String source) {
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        kotlin.jvm.internal.o.g(source, "source");
        nk2 nk2Var = ctrlInfo.N;
        int integer = nk2Var.getInteger(22);
        int integer2 = nk2Var.getInteger(9);
        long j16 = nk2Var.getLong(3);
        hq2 hq2Var = (hq2) nk2Var.getCustom(23);
        long j17 = hq2Var != null ? hq2Var.f400963g : 0L;
        boolean z16 = false;
        boolean z17 = nk2Var.getInteger(28) == 1;
        if (!z17 && integer != 1 && integer2 == 4 && j16 != 0 && j16 != j17) {
            z16 = true;
        }
        m2.j("Finder.TabPreloadWorker", "isNeedPreloadRedDot: source=" + source + ", ret=" + z16 + ", disablePreload=" + z17 + ", refreshPrefetchStatus=" + integer + ", displayTabType=" + integer2 + ", objectId=" + ah0.v.t(j16) + ", bubbleFeedId=" + ah0.v.t(j17), null);
        return z16;
    }
}
