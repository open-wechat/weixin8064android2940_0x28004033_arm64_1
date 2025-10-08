package com.tencent.mm.plugin.appbrand.utils;

import android.util.SparseArray;

/* loaded from: classes8.dex */
public abstract class h1 {
    public static final Object a(SparseArray sparseArray, int i16) {
        kotlin.jvm.internal.o.g(sparseArray, "<this>");
        int iIndexOfKey = sparseArray.indexOfKey(i16);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object objValueAt = sparseArray.valueAt(iIndexOfKey);
        sparseArray.removeAt(iIndexOfKey);
        return objValueAt;
    }
}
