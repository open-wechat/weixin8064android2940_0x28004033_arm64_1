package gp3;

import java.util.LinkedHashMap;
import java.util.Locale;

/* loaded from: classes8.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f255157a;

    /* renamed from: b, reason: collision with root package name */
    public int f255158b;

    /* renamed from: c, reason: collision with root package name */
    public int f255159c;

    /* renamed from: d, reason: collision with root package name */
    public int f255160d;

    public m(int i16) {
        if (i16 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f255157a = new LinkedHashMap(0, 0.75f, true);
    }

    public final Object a(Object obj) {
        if (obj == null) {
            return null;
        }
        synchronized (this) {
            Object obj2 = this.f255157a.get(obj);
            if (obj2 != null) {
                this.f255159c++;
                return obj2;
            }
            this.f255160d++;
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        throw new java.lang.IllegalStateException(gp3.m.class.getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.Object r2, java.lang.Object r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.f255158b     // Catch: java.lang.Throwable -> L7c
            int r0 = r0 + 1
            r1.f255158b = r0     // Catch: java.lang.Throwable -> L7c
            java.util.LinkedHashMap r0 = r1.f255157a     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r2 = r0.put(r2, r3)     // Catch: java.lang.Throwable -> L7c
            if (r2 == 0) goto L15
            int r3 = r1.f255158b     // Catch: java.lang.Throwable -> L7c
            int r3 = r3 + (-1)
            r1.f255158b = r3     // Catch: java.lang.Throwable -> L7c
        L15:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7c
        L16:
            monitor-enter(r1)
            int r3 = r1.f255158b     // Catch: java.lang.Throwable -> L79
            if (r3 < 0) goto L5c
            java.util.LinkedHashMap r3 = r1.f255157a     // Catch: java.lang.Throwable -> L79
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L79
            if (r3 == 0) goto L27
            int r3 = r1.f255158b     // Catch: java.lang.Throwable -> L79
            if (r3 != 0) goto L5c
        L27:
            int r3 = r1.f255158b     // Catch: java.lang.Throwable -> L79
            r0 = 32
            if (r3 <= r0) goto L5a
            java.util.LinkedHashMap r3 = r1.f255157a     // Catch: java.lang.Throwable -> L79
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L79
            if (r3 == 0) goto L36
            goto L5a
        L36:
            java.util.LinkedHashMap r3 = r1.f255157a     // Catch: java.lang.Throwable -> L79
            java.util.Set r3 = r3.entrySet()     // Catch: java.lang.Throwable -> L79
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L79
            java.lang.Object r3 = r3.next()     // Catch: java.lang.Throwable -> L79
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Throwable -> L79
            java.lang.Object r0 = r3.getKey()     // Catch: java.lang.Throwable -> L79
            r3.getValue()     // Catch: java.lang.Throwable -> L79
            java.util.LinkedHashMap r3 = r1.f255157a     // Catch: java.lang.Throwable -> L79
            r3.remove(r0)     // Catch: java.lang.Throwable -> L79
            int r3 = r1.f255158b     // Catch: java.lang.Throwable -> L79
            int r3 = r3 + (-1)
            r1.f255158b = r3     // Catch: java.lang.Throwable -> L79
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L79
            goto L16
        L5a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L79
            return r2
        L5c:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L79
            java.lang.Class<gp3.m> r3 = gp3.m.class
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Throwable -> L79
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L79
            r0.<init>()     // Catch: java.lang.Throwable -> L79
            r0.append(r3)     // Catch: java.lang.Throwable -> L79
            java.lang.String r3 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r3)     // Catch: java.lang.Throwable -> L79
            java.lang.String r3 = r0.toString()     // Catch: java.lang.Throwable -> L79
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L79
            throw r2     // Catch: java.lang.Throwable -> L79
        L79:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L79
            throw r2
        L7c:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L7c
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: gp3.m.b(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final Object c(Object obj) {
        Object objRemove;
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            objRemove = this.f255157a.remove(obj);
            if (objRemove != null) {
                this.f255158b--;
            }
        }
        return objRemove;
    }

    public final synchronized String toString() {
        int i16;
        int i17;
        i16 = this.f255159c;
        i17 = this.f255160d + i16;
        return String.format(Locale.getDefault(), "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", 32, Integer.valueOf(this.f255159c), Integer.valueOf(this.f255160d), Integer.valueOf(i17 != 0 ? (i16 * 100) / i17 : 0));
    }
}
