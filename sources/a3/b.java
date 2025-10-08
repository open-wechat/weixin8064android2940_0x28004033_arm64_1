package a3;

import e3.h;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* loaded from: classes10.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final h f855a = new h();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f856b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f857c;

    /* renamed from: d, reason: collision with root package name */
    public int f858d;

    /* renamed from: e, reason: collision with root package name */
    public int f859e;

    /* renamed from: f, reason: collision with root package name */
    public int f860f;

    public b(int i16) {
        if (!(i16 > 0)) {
            throw new IllegalArgumentException("maxSize <= 0".toString());
        }
        this.f856b = new HashMap(0, 0.75f);
        this.f857c = new LinkedHashSet();
    }

    public final Object a(Object obj) {
        synchronized (this.f855a) {
            Object obj2 = this.f856b.get(obj);
            if (obj2 == null) {
                this.f860f++;
                return null;
            }
            this.f857c.remove(obj);
            this.f857c.add(obj);
            this.f859e++;
            return obj2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b2, code lost:
    
        throw new java.lang.IllegalStateException("map/keySet size inconsistency");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.Object r5, java.lang.Object r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto Lb9
            if (r6 == 0) goto Lb9
            e3.h r1 = r4.f855a
            monitor-enter(r1)
            int r2 = r4.d()     // Catch: java.lang.Throwable -> Lb6
            int r2 = r2 + 1
            r4.f858d = r2     // Catch: java.lang.Throwable -> Lb6
            java.util.HashMap r2 = r4.f856b     // Catch: java.lang.Throwable -> Lb6
            java.lang.Object r6 = r2.put(r5, r6)     // Catch: java.lang.Throwable -> Lb6
            if (r6 == 0) goto L20
            int r2 = r4.d()     // Catch: java.lang.Throwable -> Lb6
            int r2 = r2 + (-1)
            r4.f858d = r2     // Catch: java.lang.Throwable -> Lb6
        L20:
            java.util.LinkedHashSet r2 = r4.f857c     // Catch: java.lang.Throwable -> Lb6
            boolean r2 = r2.contains(r5)     // Catch: java.lang.Throwable -> Lb6
            if (r2 == 0) goto L2d
            java.util.LinkedHashSet r2 = r4.f857c     // Catch: java.lang.Throwable -> Lb6
            r2.remove(r5)     // Catch: java.lang.Throwable -> Lb6
        L2d:
            java.util.LinkedHashSet r2 = r4.f857c     // Catch: java.lang.Throwable -> Lb6
            r2.add(r5)     // Catch: java.lang.Throwable -> Lb6
            monitor-exit(r1)
        L33:
            e3.h r5 = r4.f855a
            monitor-enter(r5)
            int r1 = r4.d()     // Catch: java.lang.Throwable -> Lb3
            if (r1 < 0) goto Lab
            java.util.HashMap r1 = r4.f856b     // Catch: java.lang.Throwable -> Lb3
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> Lb3
            if (r1 == 0) goto L4a
            int r1 = r4.d()     // Catch: java.lang.Throwable -> Lb3
            if (r1 != 0) goto Lab
        L4a:
            java.util.HashMap r1 = r4.f856b     // Catch: java.lang.Throwable -> Lb3
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> Lb3
            java.util.LinkedHashSet r2 = r4.f857c     // Catch: java.lang.Throwable -> Lb3
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> Lb3
            if (r1 != r2) goto Lab
            int r1 = r4.d()     // Catch: java.lang.Throwable -> Lb3
            r2 = 16
            if (r1 <= r2) goto L9c
            java.util.HashMap r1 = r4.f856b     // Catch: java.lang.Throwable -> Lb3
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> Lb3
            if (r1 != 0) goto L9c
            java.util.LinkedHashSet r1 = r4.f857c     // Catch: java.lang.Throwable -> Lb3
            java.lang.Object r1 = ph5.n0.U(r1)     // Catch: java.lang.Throwable -> Lb3
            java.util.HashMap r2 = r4.f856b     // Catch: java.lang.Throwable -> Lb3
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> Lb3
            if (r2 == 0) goto L94
            java.util.HashMap r3 = r4.f856b     // Catch: java.lang.Throwable -> Lb3
            java.util.Map r3 = kotlin.jvm.internal.m0.c(r3)     // Catch: java.lang.Throwable -> Lb3
            r3.remove(r1)     // Catch: java.lang.Throwable -> Lb3
            java.util.LinkedHashSet r3 = r4.f857c     // Catch: java.lang.Throwable -> Lb3
            java.util.Collection r3 = kotlin.jvm.internal.m0.a(r3)     // Catch: java.lang.Throwable -> Lb3
            r3.remove(r1)     // Catch: java.lang.Throwable -> Lb3
            int r3 = r4.d()     // Catch: java.lang.Throwable -> Lb3
            kotlin.jvm.internal.o.d(r1)     // Catch: java.lang.Throwable -> Lb3
            int r3 = r3 + (-1)
            r4.f858d = r3     // Catch: java.lang.Throwable -> Lb3
            goto L9e
        L94:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r0 = "inconsistent state"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> Lb3
            throw r6     // Catch: java.lang.Throwable -> Lb3
        L9c:
            r1 = r0
            r2 = r1
        L9e:
            monitor-exit(r5)
            if (r1 != 0) goto La4
            if (r2 != 0) goto La4
            return r6
        La4:
            kotlin.jvm.internal.o.d(r1)
            kotlin.jvm.internal.o.d(r2)
            goto L33
        Lab:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r0 = "map/keySet size inconsistency"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> Lb3
            throw r6     // Catch: java.lang.Throwable -> Lb3
        Lb3:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        Lb6:
            r5 = move-exception
            monitor-exit(r1)
            throw r5
        Lb9:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.b.b(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final Object c(Object obj) {
        Object objRemove;
        obj.getClass();
        synchronized (this.f855a) {
            objRemove = this.f856b.remove(obj);
            this.f857c.remove(obj);
            if (objRemove != null) {
                this.f858d = d() - 1;
            }
        }
        return objRemove;
    }

    public final int d() {
        int i16;
        synchronized (this.f855a) {
            i16 = this.f858d;
        }
        return i16;
    }

    public String toString() {
        String str;
        synchronized (this.f855a) {
            int i16 = this.f859e;
            int i17 = this.f860f + i16;
            str = "LruCache[maxSize=16,hits=" + this.f859e + ",misses=" + this.f860f + ",hitRate=" + (i17 != 0 ? (i16 * 100) / i17 : 0) + "%]";
        }
        return str;
    }
}
