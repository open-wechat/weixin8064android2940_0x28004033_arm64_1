package com.tencent.mm.plugin.finder.live.plugin;

import java.util.Comparator;
import wq4.ku1;

/* loaded from: classes.dex */
public final class eb0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((ku1) obj2).getLong(5)), Long.valueOf(((ku1) obj).getLong(5)));
    }
}
