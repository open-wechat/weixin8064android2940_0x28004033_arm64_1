package com.tencent.mm.plugin.vlog.parallel;

import java.util.Comparator;

/* loaded from: classes13.dex */
public final class g implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((d) obj).getIndex()), Integer.valueOf(((d) obj2).getIndex()));
    }
}
