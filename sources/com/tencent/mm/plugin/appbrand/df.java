package com.tencent.mm.plugin.appbrand;

import java.util.ArrayList;
import java.util.Comparator;

/* loaded from: classes8.dex */
public final class df extends ArrayList {

    /* renamed from: d, reason: collision with root package name */
    public final Comparator f73554d;

    public df(Comparator comparator) {
        kotlin.jvm.internal.o.g(comparator, "comparator");
        this.f73554d = comparator;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        int size;
        int size2 = super.size() - 1;
        int size3 = super.size();
        boolean z16 = false;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            if (i16 >= size3) {
                size = 0;
                break;
            }
            int i18 = (i17 + size2) >>> 1;
            E e16 = get(i18);
            Comparator comparator = this.f73554d;
            if (comparator.compare(obj, e16) < 0) {
                size2 = i18;
            } else {
                i17 = i18 + 1;
            }
            if (i17 == size2) {
                if (comparator.compare(obj, get(i17)) >= 0) {
                    i17++;
                }
                size = i17;
                z16 = true;
            } else {
                i16++;
            }
        }
        if (!z16) {
            size = super.size();
        }
        add(size, obj);
        return true;
    }
}
