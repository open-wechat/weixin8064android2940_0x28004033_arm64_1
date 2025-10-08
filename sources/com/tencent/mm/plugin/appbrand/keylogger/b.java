package com.tencent.mm.plugin.appbrand.keylogger;

import java.util.Comparator;

/* loaded from: classes8.dex */
public class b implements Comparator {
    public b(d dVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long j16 = ((c) obj).f79271a.f79263d;
        long j17 = ((c) obj2).f79271a.f79263d;
        if (j16 > j17) {
            return 1;
        }
        return j16 < j17 ? -1 : 0;
    }
}
