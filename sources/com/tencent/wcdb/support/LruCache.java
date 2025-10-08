package com.tencent.wcdb.support;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class LruCache<K, V> {
    private int createCount;
    private int evictionCount;
    private int hitCount;
    private final LinkedHashMap<K, V> map;
    private int maxSize;
    private int missCount;
    private int putCount;
    private int size;

    public LruCache(int i16) {
        if (i16 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.maxSize = i16;
        this.map = new LinkedHashMap<>(0, 0.75f, true);
    }

    private int safeSizeOf(K k16, V v16) {
        int iSizeOf = sizeOf(k16, v16);
        if (iSizeOf >= 0) {
            return iSizeOf;
        }
        throw new IllegalStateException("Negative size: " + k16 + "=" + v16);
    }

    public V create(K k16) {
        return null;
    }

    public final synchronized int createCount() {
        return this.createCount;
    }

    public void entryRemoved(boolean z16, K k16, V v16, V v17) {
    }

    public final void evictAll() {
        trimToSize(-1);
    }

    public final synchronized int evictionCount() {
        return this.evictionCount;
    }

    public final V get(K k16) {
        V v16;
        if (k16 == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            V v17 = this.map.get(k16);
            if (v17 != null) {
                this.hitCount++;
                return v17;
            }
            this.missCount++;
            V vCreate = create(k16);
            if (vCreate == null) {
                return null;
            }
            synchronized (this) {
                this.createCount++;
                v16 = (V) this.map.put(k16, vCreate);
                if (v16 != null) {
                    this.map.put(k16, v16);
                } else {
                    this.size += safeSizeOf(k16, vCreate);
                }
            }
            if (v16 != null) {
                entryRemoved(false, k16, vCreate, v16);
                return v16;
            }
            trimToSize(this.maxSize);
            return vCreate;
        }
    }

    public final synchronized int hitCount() {
        return this.hitCount;
    }

    public final synchronized int maxSize() {
        return this.maxSize;
    }

    public final synchronized int missCount() {
        return this.missCount;
    }

    public final V put(K k16, V v16) {
        V vPut;
        if (k16 == null || v16 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.putCount++;
            this.size += safeSizeOf(k16, v16);
            vPut = this.map.put(k16, v16);
            if (vPut != null) {
                this.size -= safeSizeOf(k16, vPut);
            }
        }
        if (vPut != null) {
            entryRemoved(false, k16, vPut, v16);
        }
        trimToSize(this.maxSize);
        return vPut;
    }

    public final synchronized int putCount() {
        return this.putCount;
    }

    public final V remove(K k16) {
        V vRemove;
        if (k16 == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            vRemove = this.map.remove(k16);
            if (vRemove != null) {
                this.size -= safeSizeOf(k16, vRemove);
            }
        }
        if (vRemove != null) {
            entryRemoved(false, k16, vRemove, null);
        }
        return vRemove;
    }

    public void resize(int i16) {
        if (i16 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        synchronized (this) {
            this.maxSize = i16;
        }
        trimToSize(i16);
    }

    public final synchronized int size() {
        return this.size;
    }

    public int sizeOf(K k16, V v16) {
        return 1;
    }

    public final synchronized Map<K, V> snapshot() {
        return new LinkedHashMap(this.map);
    }

    public final synchronized String toString() {
        int i16;
        int i17;
        i16 = this.hitCount;
        i17 = this.missCount + i16;
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.maxSize), Integer.valueOf(this.hitCount), Integer.valueOf(this.missCount), Integer.valueOf(i17 != 0 ? (i16 * 100) / i17 : 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void trimToSize(int r6) {
        /*
            r5 = this;
        L0:
            monitor-enter(r5)
            int r0 = r5.size     // Catch: java.lang.Throwable -> L87
            if (r0 < 0) goto L68
            java.util.LinkedHashMap<K, V> r0 = r5.map     // Catch: java.lang.Throwable -> L87
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L11
            int r0 = r5.size     // Catch: java.lang.Throwable -> L87
            if (r0 != 0) goto L68
        L11:
            int r0 = r5.size     // Catch: java.lang.Throwable -> L87
            if (r0 <= r6) goto L66
            java.util.LinkedHashMap<K, V> r0 = r5.map     // Catch: java.lang.Throwable -> L87
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L1e
            goto L66
        L1e:
            java.util.LinkedHashMap<K, V> r0 = r5.map     // Catch: java.lang.Throwable -> L87
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L87
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L87
            boolean r0 = r0.hasNext()     // Catch: java.lang.Throwable -> L87
            r1 = 0
            if (r0 == 0) goto L40
            java.util.LinkedHashMap<K, V> r0 = r5.map     // Catch: java.lang.Throwable -> L87
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L87
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L87
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L87
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L87
            goto L41
        L40:
            r0 = r1
        L41:
            if (r0 != 0) goto L45
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L87
            goto L67
        L45:
            java.lang.Object r2 = r0.getKey()     // Catch: java.lang.Throwable -> L87
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L87
            java.util.LinkedHashMap<K, V> r3 = r5.map     // Catch: java.lang.Throwable -> L87
            r3.remove(r2)     // Catch: java.lang.Throwable -> L87
            int r3 = r5.size     // Catch: java.lang.Throwable -> L87
            int r4 = r5.safeSizeOf(r2, r0)     // Catch: java.lang.Throwable -> L87
            int r3 = r3 - r4
            r5.size = r3     // Catch: java.lang.Throwable -> L87
            int r3 = r5.evictionCount     // Catch: java.lang.Throwable -> L87
            r4 = 1
            int r3 = r3 + r4
            r5.evictionCount = r3     // Catch: java.lang.Throwable -> L87
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L87
            r5.entryRemoved(r4, r2, r0, r1)
            goto L0
        L66:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L87
        L67:
            return
        L68:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L87
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L87
            r0.<init>()     // Catch: java.lang.Throwable -> L87
            java.lang.Class r1 = r5.getClass()     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L87
            r0.append(r1)     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L87
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L87
            throw r6     // Catch: java.lang.Throwable -> L87
        L87:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L87
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.wcdb.support.LruCache.trimToSize(int):void");
    }
}
