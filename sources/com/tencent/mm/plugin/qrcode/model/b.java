package com.tencent.mm.plugin.qrcode.model;

import android.util.SparseIntArray;

/* loaded from: classes8.dex */
public class b extends SparseIntArray {
    public b() {
        put(2, 1012);
        put(4, 1012);
        put(1, 1013);
    }

    @Override // android.util.SparseIntArray
    public int get(int i16) {
        return get(i16, 1011);
    }
}
