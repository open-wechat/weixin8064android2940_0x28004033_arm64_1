package com.tencent.mm.sdk.platformtools;

import android.util.SparseIntArray;

/* loaded from: classes8.dex */
public class b8 {

    /* renamed from: a, reason: collision with root package name */
    public final SparseIntArray f181996a = new SparseIntArray();

    public void a(Object obj, int i16) {
        if (obj == null) {
            return;
        }
        this.f181996a.put(obj.hashCode(), i16);
    }
}
