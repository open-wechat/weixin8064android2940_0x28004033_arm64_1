package com.tencent.mm.pluginsdk.ui.tools;

import java.util.Comparator;

/* loaded from: classes10.dex */
public final class k2 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final k2 f181293d = new k2();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long j16 = ((g2) obj).f181193b;
        long j17 = ((g2) obj2).f181193b;
        if (j16 == j17) {
            return 0;
        }
        return j16 > j17 ? -1 : 1;
    }
}
