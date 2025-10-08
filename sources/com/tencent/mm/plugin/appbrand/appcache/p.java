package com.tencent.mm.plugin.appbrand.appcache;

import android.util.SparseIntArray;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f71315a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        f71315a = sparseIntArray;
        sparseIntArray.put(0, 0);
        sparseIntArray.put(1, R.string.f46015j9);
        sparseIntArray.put(2, R.string.f46014j8);
    }

    public static String a(int i16) {
        int i17 = f71315a.get(i16, 0);
        return i17 == 0 ? "" : com.tencent.mm.sdk.platformtools.a3.f181964e.getString(i17);
    }
}
