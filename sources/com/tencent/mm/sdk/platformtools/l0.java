package com.tencent.mm.sdk.platformtools;

import java.util.List;

/* loaded from: classes9.dex */
public final class l0 {
    public l0(kotlin.jvm.internal.i iVar) {
    }

    public final m0 a(String bssidCache) {
        kotlin.jvm.internal.o.g(bssidCache, "bssidCache");
        m2.j("MicroMsg.ConnectivityCompat", "parse bssidCache: ".concat(bssidCache), null);
        List listB0 = wk5.n0.b0(bssidCache, new String[]{","}, false, 0, 6, null);
        return listB0.size() == 2 ? new m0((String) listB0.get(0), Long.parseLong((String) listB0.get(1))) : new m0("02:00:00:00:00:00", 0L);
    }
}
