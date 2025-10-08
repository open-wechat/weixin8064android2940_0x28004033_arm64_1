package com.tencent.mm.feature.performance.adpf;

import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class m2 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((AtomicInteger) ((Map.Entry) obj2).getValue()).get()), Integer.valueOf(((AtomicInteger) ((Map.Entry) obj).getValue()).get()));
    }
}
