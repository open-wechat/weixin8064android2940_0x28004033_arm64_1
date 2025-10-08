package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.util.SparseArray;
import java.util.HashMap;

/* loaded from: classes8.dex */
public enum d {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f74714d = new SparseArray(2);

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f74715e = new HashMap();

    d() {
    }

    public c41.a a(String str) {
        int iHashCode = str.hashCode();
        synchronized (this.f74714d) {
            int iIndexOfKey = this.f74714d.indexOfKey(iHashCode);
            if (iIndexOfKey >= 0) {
                return (c41.a) this.f74714d.valueAt(iIndexOfKey);
            }
            c41.a aVar = new c41.a();
            this.f74714d.put(iHashCode, aVar);
            return aVar;
        }
    }
}
