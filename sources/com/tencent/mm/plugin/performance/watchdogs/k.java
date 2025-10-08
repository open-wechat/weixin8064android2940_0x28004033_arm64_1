package com.tencent.mm.plugin.performance.watchdogs;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes6.dex */
public class k implements Comparator {
    public k(j jVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Map.Entry entry = (Map.Entry) obj;
        Map.Entry entry2 = (Map.Entry) obj2;
        if (entry2.getValue() == null || entry.getValue() == null) {
            return 0;
        }
        return ((Integer) entry2.getValue()).intValue() - ((Integer) entry.getValue()).intValue();
    }
}
