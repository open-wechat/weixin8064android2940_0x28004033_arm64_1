package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.util.SparseLongArray;

/* loaded from: classes8.dex */
public final class h3 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SparseLongArray get() {
        SparseLongArray sparseLongArray = (SparseLongArray) super.get();
        if (sparseLongArray != null) {
            return sparseLongArray;
        }
        SparseLongArray sparseLongArray2 = new SparseLongArray();
        set(sparseLongArray2);
        return sparseLongArray2;
    }
}
