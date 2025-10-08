package com.tencent.mm.plugin.appbrand;

import java.util.Comparator;

/* loaded from: classes8.dex */
public final class f0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f73616d = new f0();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long j16 = ((com.tencent.mm.plugin.appbrand.appstorage.l0) obj2).f71857d;
        long j17 = ((com.tencent.mm.plugin.appbrand.appstorage.l0) obj).f71857d;
        if (j16 - j17 > 0) {
            return 1;
        }
        return j16 == j17 ? 0 : -1;
    }
}
