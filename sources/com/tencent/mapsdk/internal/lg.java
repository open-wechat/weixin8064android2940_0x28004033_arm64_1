package com.tencent.mapsdk.internal;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes11.dex */
public class lg<K, V> {

    /* renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<K, V> f31735a;

    /* renamed from: b, reason: collision with root package name */
    private int f31736b;

    /* renamed from: c, reason: collision with root package name */
    private int f31737c;

    /* renamed from: d, reason: collision with root package name */
    private int f31738d;

    /* renamed from: e, reason: collision with root package name */
    private int f31739e;

    /* renamed from: f, reason: collision with root package name */
    private int f31740f;

    /* renamed from: g, reason: collision with root package name */
    private int f31741g;

    /* renamed from: h, reason: collision with root package name */
    private int f31742h;

    public lg(int i16) {
        if (i16 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f31737c = i16;
        this.f31735a = new LinkedHashMap<>(0, 0.75f, true);
    }

    private static V e() {
        return null;
    }

    private synchronized int f() {
        return this.f31741g;
    }

    private synchronized int g() {
        return this.f31742h;
    }

    private synchronized int h() {
        return this.f31739e;
    }

    private synchronized int i() {
        return this.f31738d;
    }

    private synchronized int j() {
        return this.f31740f;
    }

    public int a(V v16) {
        return 1;
    }

    public final V b(K k16) {
        if (k16 == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            V v16 = this.f31735a.get(k16);
            if (v16 != null) {
                this.f31741g++;
                return v16;
            }
            this.f31742h++;
            return null;
        }
    }

    public final V c(K k16) {
        V vRemove;
        if (k16 == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            vRemove = this.f31735a.remove(k16);
            if (vRemove != null) {
                this.f31736b -= b(k16, vRemove);
            }
        }
        if (vRemove != null) {
            a(false, k16, vRemove, null);
        }
        return vRemove;
    }

    public final synchronized Map<K, V> d() {
        return new LinkedHashMap(this.f31735a);
    }

    public final synchronized String toString() {
        int i16;
        int i17;
        i16 = this.f31741g;
        i17 = this.f31742h + i16;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f31737c), Integer.valueOf(this.f31741g), Integer.valueOf(this.f31742h), Integer.valueOf(i17 != 0 ? (i16 * 100) / i17 : 0));
    }

    public void a(boolean z16, K k16, V v16, V v17) {
    }

    public final void a(int i16) {
        if (i16 > 0) {
            synchronized (this) {
                this.f31737c = i16;
            }
            b(i16);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(int r5) {
        /*
            r4 = this;
        L0:
            monitor-enter(r4)
            int r0 = r4.f31736b     // Catch: java.lang.Throwable -> L71
            if (r0 < 0) goto L52
            java.util.LinkedHashMap<K, V> r0 = r4.f31735a     // Catch: java.lang.Throwable -> L71
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L11
            int r0 = r4.f31736b     // Catch: java.lang.Throwable -> L71
            if (r0 != 0) goto L52
        L11:
            int r0 = r4.f31736b     // Catch: java.lang.Throwable -> L71
            if (r0 <= r5) goto L50
            java.util.LinkedHashMap<K, V> r0 = r4.f31735a     // Catch: java.lang.Throwable -> L71
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L1e
            goto L50
        L1e:
            java.util.LinkedHashMap<K, V> r0 = r4.f31735a     // Catch: java.lang.Throwable -> L71
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L71
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L71
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L71
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L71
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L71
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L71
            java.util.LinkedHashMap<K, V> r2 = r4.f31735a     // Catch: java.lang.Throwable -> L71
            r2.remove(r1)     // Catch: java.lang.Throwable -> L71
            int r2 = r4.f31736b     // Catch: java.lang.Throwable -> L71
            int r3 = r4.b(r1, r0)     // Catch: java.lang.Throwable -> L71
            int r2 = r2 - r3
            r4.f31736b = r2     // Catch: java.lang.Throwable -> L71
            int r2 = r4.f31740f     // Catch: java.lang.Throwable -> L71
            r3 = 1
            int r2 = r2 + r3
            r4.f31740f = r2     // Catch: java.lang.Throwable -> L71
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L71
            r2 = 0
            r4.a(r3, r1, r0, r2)
            goto L0
        L50:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L71
            return
        L52:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L71
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L71
            r0.<init>()     // Catch: java.lang.Throwable -> L71
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.Throwable -> L71
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L71
            r0.append(r1)     // Catch: java.lang.Throwable -> L71
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L71
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L71
            throw r5     // Catch: java.lang.Throwable -> L71
        L71:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L71
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.lg.b(int):void");
    }

    public final synchronized int c() {
        return this.f31737c;
    }

    public final V a(K k16, V v16) {
        V vPut;
        if (k16 != null && v16 != null) {
            synchronized (this) {
                this.f31738d++;
                this.f31736b += b(k16, v16);
                vPut = this.f31735a.put(k16, v16);
                if (vPut != null) {
                    this.f31736b -= b(k16, vPut);
                }
            }
            if (vPut != null) {
                a(false, k16, vPut, v16);
            }
            b(this.f31737c);
            return vPut;
        }
        throw new NullPointerException("key == null || value == null");
    }

    public final void a() {
        b(-1);
    }

    private int b(K k16, V v16) {
        int iA = a((lg<K, V>) v16);
        if (iA >= 0) {
            return iA;
        }
        throw new IllegalStateException("Negative size: " + k16 + "=" + v16);
    }

    public final synchronized int b() {
        return this.f31736b;
    }
}
