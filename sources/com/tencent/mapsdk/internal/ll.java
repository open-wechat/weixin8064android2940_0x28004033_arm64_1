package com.tencent.mapsdk.internal;

import java.util.HashMap;

/* loaded from: classes11.dex */
public final class ll<T, K> {

    /* renamed from: a, reason: collision with root package name */
    private static final int f31767a = 1024;

    /* renamed from: b, reason: collision with root package name */
    private HashMap<T, K> f31768b;

    /* renamed from: c, reason: collision with root package name */
    private int f31769c = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f31770d = 1024;

    private void a(int i16) {
        this.f31770d = i16;
    }

    private synchronized void b(T t16) {
        HashMap<T, K> map = this.f31768b;
        if (map == null) {
            return;
        }
        map.remove(t16);
    }

    public final synchronized void a(T t16, K k16) {
        if (this.f31768b == null) {
            this.f31768b = new HashMap<>();
        }
        this.f31768b.put(t16, k16);
    }

    public final synchronized K a(T t16) {
        HashMap<T, K> map = this.f31768b;
        if (map == null) {
            return null;
        }
        return map.get(t16);
    }
}
