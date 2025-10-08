package com.tencent.mm.plugin.performance.watchdogs;

import java.util.Comparator;

/* loaded from: classes11.dex */
public class w0 implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Long.compare(((y0) obj2).a(), ((y0) obj).a());
    }
}
