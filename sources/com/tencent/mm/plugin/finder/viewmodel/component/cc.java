package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.Comparator;
import wq4.u06;

/* loaded from: classes2.dex */
public final class cc implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((u06) obj2).getLong(16)), Long.valueOf(((u06) obj).getLong(16)));
    }
}
