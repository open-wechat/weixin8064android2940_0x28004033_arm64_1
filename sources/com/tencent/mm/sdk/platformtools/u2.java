package com.tencent.mm.sdk.platformtools;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public class u2 {

    /* renamed from: a */
    public final LinkedHashMap f182527a;

    /* renamed from: b */
    public int f182528b;

    /* renamed from: c */
    public int f182529c;

    /* renamed from: d */
    public int f182530d;

    /* renamed from: e */
    public int f182531e;

    /* renamed from: f */
    public int f182532f;

    /* renamed from: g */
    public int f182533g;

    /* renamed from: h */
    public int f182534h;

    public u2(int i16) {
        if (i16 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f182529c = i16;
        this.f182527a = new LinkedHashMap(0, 0.75f, true);
    }

    public final synchronized int a() {
        return this.f182534h;
    }

    public final synchronized int b() {
        return this.f182531e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0070, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(int r5) {
        /*
            r4 = this;
        L0:
            monitor-enter(r4)
            int r0 = r4.f182528b     // Catch: java.lang.Throwable -> L71
            if (r0 < 0) goto L52
            java.util.LinkedHashMap r0 = r4.f182527a     // Catch: java.lang.Throwable -> L71
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L11
            int r0 = r4.f182528b     // Catch: java.lang.Throwable -> L71
            if (r0 != 0) goto L52
        L11:
            int r0 = r4.f182528b     // Catch: java.lang.Throwable -> L71
            if (r0 <= r5) goto L50
            java.util.LinkedHashMap r0 = r4.f182527a     // Catch: java.lang.Throwable -> L71
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L1e
            goto L50
        L1e:
            java.util.LinkedHashMap r0 = r4.f182527a     // Catch: java.lang.Throwable -> L71
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L71
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L71
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L71
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L71
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L71
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L71
            java.util.LinkedHashMap r2 = r4.f182527a     // Catch: java.lang.Throwable -> L71
            r2.remove(r1)     // Catch: java.lang.Throwable -> L71
            int r2 = r4.f182528b     // Catch: java.lang.Throwable -> L71
            int r3 = r4.r(r1, r0)     // Catch: java.lang.Throwable -> L71
            int r2 = r2 - r3
            r4.f182528b = r2     // Catch: java.lang.Throwable -> L71
            int r2 = r4.f182532f     // Catch: java.lang.Throwable -> L71
            r3 = 1
            int r2 = r2 + r3
            r4.f182532f = r2     // Catch: java.lang.Throwable -> L71
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L71
            r2 = 0
            r4.o(r3, r1, r0, r2)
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.u2.c(int):void");
    }

    public final synchronized int d() {
        return this.f182533g;
    }

    public final synchronized int f() {
        return this.f182530d;
    }

    public int g(Object obj, Object obj2) {
        return 1;
    }

    public final Object get(Object obj) {
        Object objPut;
        if (obj == null) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.LruMap", "key == null %s", c4.b(true));
            return null;
        }
        synchronized (this) {
            Object obj2 = this.f182527a.get(obj);
            if (obj2 != null) {
                this.f182533g++;
                return obj2;
            }
            this.f182534h++;
            Object objN = n(obj);
            if (objN == null) {
                return null;
            }
            synchronized (this) {
                this.f182531e++;
                objPut = this.f182527a.put(obj, objN);
                if (objPut != null) {
                    this.f182527a.put(obj, objPut);
                } else {
                    this.f182528b += r(obj, objN);
                }
            }
            if (objPut != null) {
                o(false, obj, objN, objPut);
                return objPut;
            }
            c(this.f182529c);
            return objN;
        }
    }

    public final synchronized int h() {
        return this.f182532f;
    }

    public Object i(Object obj) {
        return get(obj);
    }

    public synchronized boolean k(Object obj) {
        return this.f182527a.containsKey(obj);
    }

    public Set keySet() {
        return this.f182527a.keySet();
    }

    public final synchronized Map l() {
        return new LinkedHashMap(this.f182527a);
    }

    public synchronized boolean m(Object obj) {
        return get(obj) != null;
    }

    public Object n(Object obj) {
        return null;
    }

    public void o(boolean z16, Object obj, Object obj2, Object obj3) {
    }

    public Set p() {
        return this.f182527a.entrySet();
    }

    public final Object put(Object obj, Object obj2) {
        Object objPut;
        if (obj == null || obj2 == null) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.LruMap", "put key == null or value == null [%s, %s], %s", obj, obj2, c4.b(true));
        }
        synchronized (this) {
            this.f182530d++;
            this.f182528b += r(obj, obj2);
            objPut = this.f182527a.put(obj, obj2);
            if (objPut != null) {
                this.f182528b -= r(obj, objPut);
            }
        }
        if (objPut != null) {
            o(false, obj, objPut, obj2);
        }
        c(this.f182529c);
        return objPut;
    }

    public final synchronized int q() {
        return this.f182529c;
    }

    public final int r(Object obj, Object obj2) {
        int iG = g(obj, obj2);
        if (iG >= 0) {
            return iG;
        }
        throw new IllegalStateException("Negative size: " + obj + "=" + obj2);
    }

    public final Object remove(Object obj) {
        Object objRemove;
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            objRemove = this.f182527a.remove(obj);
            if (objRemove != null) {
                this.f182528b -= r(obj, objRemove);
            }
        }
        if (objRemove != null) {
            o(false, obj, objRemove, null);
        }
        return objRemove;
    }

    public synchronized void s(int i16) {
        if (i16 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        m2.j("LruCache", "setMaxSize %s", Integer.valueOf(i16));
        this.f182529c = i16;
    }

    public final synchronized int size() {
        return this.f182528b;
    }

    public final synchronized String toString() {
        int i16;
        int i17;
        i16 = this.f182533g;
        i17 = this.f182534h + i16;
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f182529c), Integer.valueOf(this.f182533g), Integer.valueOf(this.f182534h), Integer.valueOf(i17 != 0 ? (i16 * 100) / i17 : 0));
    }

    public Collection values() {
        return this.f182527a.values();
    }
}
