package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Comparator;

/* loaded from: classes3.dex */
public final class c6 implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        d6 o16 = (d6) obj;
        d6 o26 = (d6) obj2;
        kotlin.jvm.internal.o.g(o16, "o1");
        kotlin.jvm.internal.o.g(o26, "o2");
        for (int i16 = 0; i16 < 3; i16++) {
            int i17 = o16.f71109b[i16];
            int i18 = o26.f71109b[i16];
            if (i17 != i18) {
                return i17 - i18;
            }
        }
        return 0;
    }
}
