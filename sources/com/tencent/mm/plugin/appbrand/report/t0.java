package com.tencent.mm.plugin.appbrand.report;

import android.util.SparseIntArray;

/* loaded from: classes8.dex */
public abstract class t0 {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f83310a = new SparseIntArray();

    public static final void a(String str, int i16) {
        if (str != null) {
            int iHashCode = str.hashCode();
            SparseIntArray sparseIntArray = f83310a;
            synchronized (sparseIntArray) {
                sparseIntArray.put(iHashCode, i16);
            }
        }
    }

    public static final int b(String str, int i16) {
        int i17;
        if (str == null) {
            return i16;
        }
        int iHashCode = str.hashCode();
        SparseIntArray sparseIntArray = f83310a;
        synchronized (sparseIntArray) {
            i17 = sparseIntArray.get(iHashCode, i16);
        }
        return i17;
    }
}
