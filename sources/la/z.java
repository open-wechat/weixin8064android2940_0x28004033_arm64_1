package la;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes14.dex */
public class z extends AbstractMap implements ConcurrentMap, Serializable {

    /* renamed from: p */
    public static final w f296963p = new c();

    /* renamed from: d */
    public final transient int f296964d;

    /* renamed from: e */
    public final transient int f296965e;

    /* renamed from: f */
    public final transient m[] f296966f;

    /* renamed from: g */
    public final int f296967g;

    /* renamed from: h */
    public final ka.c f296968h;

    /* renamed from: i */
    public final transient i f296969i;

    /* renamed from: m */
    public transient Set f296970m;

    /* renamed from: n */
    public transient Collection f296971n;

    /* renamed from: o */
    public transient Set f296972o;

    public z(b bVar, i iVar) {
        bVar.getClass();
        this.f296967g = Math.min(4, 65536);
        ka.a aVar = ka.a.f287897d;
        if (aVar == null) {
            throw new NullPointerException("Both parameters are null");
        }
        this.f296968h = aVar;
        this.f296969i = iVar;
        int iMin = Math.min(16, 1073741824);
        int i16 = 1;
        int i17 = 0;
        int i18 = 1;
        int i19 = 0;
        while (i18 < this.f296967g) {
            i19++;
            i18 <<= 1;
        }
        this.f296965e = 32 - i19;
        this.f296964d = i18 - 1;
        this.f296966f = new m[i18];
        int i26 = iMin / i18;
        while (i16 < (i18 * i26 < iMin ? i26 + 1 : i26)) {
            i16 <<= 1;
        }
        while (true) {
            m[] mVarArr = this.f296966f;
            if (i17 >= mVarArr.length) {
                return;
            }
            mVarArr[i17] = this.f296969i.c(this, i16, -1);
            i17++;
        }
    }

    public static ArrayList a(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        it.getClass();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public int b(Object obj) {
        int iB;
        ka.c cVar = this.f296968h;
        if (obj == null) {
            cVar.getClass();
            iB = 0;
        } else {
            iB = cVar.b(obj);
        }
        int i16 = iB + ((iB << 15) ^ (-12931));
        int i17 = i16 ^ (i16 >>> 10);
        int i18 = i17 + (i17 << 3);
        int i19 = i18 ^ (i18 >>> 6);
        int i26 = i19 + (i19 << 2) + (i19 << 14);
        return i26 ^ (i26 >>> 16);
    }

    public m c(int i16) {
        return this.f296966f[(i16 >>> this.f296965e) & this.f296964d];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        m[] mVarArr = this.f296966f;
        int length = mVarArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            m mVar = mVarArr[i16];
            if (mVar.f296948e != 0) {
                mVar.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = mVar.f296951h;
                    for (int i17 = 0; i17 < atomicReferenceArray.length(); i17++) {
                        atomicReferenceArray.set(i17, null);
                    }
                    mVar.d();
                    mVar.f296952i.set(0);
                    mVar.f296949f++;
                    mVar.f296948e = 0;
                } finally {
                    mVar.unlock();
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        h hVarC;
        boolean z16 = false;
        if (obj == null) {
            return false;
        }
        int iB = b(obj);
        m mVarC = c(iB);
        mVarC.getClass();
        try {
            if (mVarC.f296948e != 0 && (hVarC = mVarC.c(obj, iB)) != null) {
                if (hVarC.getValue() != null) {
                    z16 = true;
                }
            }
            return z16;
        } finally {
            mVarC.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.concurrent.atomic.AtomicReferenceArray] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Object value;
        boolean z16 = false;
        if (obj == null) {
            return false;
        }
        m[] mVarArr = this.f296966f;
        long j16 = -1;
        int i16 = 0;
        while (i16 < 3) {
            int length = mVarArr.length;
            long j17 = 0;
            for (?? r102 = z16; r102 < length; r102++) {
                m mVar = mVarArr[r102];
                int i17 = mVar.f296948e;
                ?? r122 = mVar.f296951h;
                for (?? r132 = z16; r132 < r122.length(); r132++) {
                    for (h hVarB = (h) r122.get(r132); hVarB != null; hVarB = hVarB.b()) {
                        if (hVarB.getKey() == null || (value = hVarB.getValue()) == null) {
                            mVar.l();
                            value = null;
                        }
                        if (value != null && this.f296969i.b().h().c(obj, value)) {
                            return true;
                        }
                    }
                }
                j17 += mVar.f296949f;
                z16 = false;
            }
            if (j17 == j16) {
                return false;
            }
            i16++;
            j16 = j17;
            z16 = false;
        }
        return z16;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f296972o;
        if (set != null) {
            return set;
        }
        f fVar = new f(this);
        this.f296972o = fVar;
        return fVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Object value = null;
        if (obj == null) {
            return null;
        }
        int iB = b(obj);
        m mVarC = c(iB);
        mVarC.getClass();
        try {
            h hVarC = mVarC.c(obj, iB);
            if (hVarC != null && (value = hVarC.getValue()) == null) {
                mVarC.l();
            }
            return value;
        } finally {
            mVarC.f();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        m[] mVarArr = this.f296966f;
        long j16 = 0;
        for (int i16 = 0; i16 < mVarArr.length; i16++) {
            if (mVarArr[i16].f296948e != 0) {
                return false;
            }
            j16 += mVarArr[i16].f296949f;
        }
        if (j16 == 0) {
            return true;
        }
        for (int i17 = 0; i17 < mVarArr.length; i17++) {
            if (mVarArr[i17].f296948e != 0) {
                return false;
            }
            j16 -= mVarArr[i17].f296949f;
        }
        return j16 == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f296970m;
        if (set != null) {
            return set;
        }
        k kVar = new k(this);
        this.f296970m = kVar;
        return kVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iB = b(obj);
        return c(iB).g(obj, iB, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object putIfAbsent(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iB = b(obj);
        return c(iB).g(obj, iB, obj2, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x003a, code lost:
    
        r11 = r7.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x003e, code lost:
    
        if (r11 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0045, code lost:
    
        if (r7.getValue() != null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0047, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0049, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        if (r1 == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x004c, code lost:
    
        r2.f296949f++;
        r0 = r2.h(r6, r7);
        r1 = r2.f296948e - 1;
        r3.set(r4, r0);
        r2.f296948e = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:?, code lost:
    
        return r11;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object remove(java.lang.Object r11) {
        /*
            r10 = this;
            r0 = 0
            if (r11 != 0) goto L4
            return r0
        L4:
            int r1 = r10.b(r11)
            la.m r2 = r10.c(r1)
            r2.lock()
            r2.i()     // Catch: java.lang.Throwable -> L6b
            java.util.concurrent.atomic.AtomicReferenceArray r3 = r2.f296951h     // Catch: java.lang.Throwable -> L6b
            int r4 = r3.length()     // Catch: java.lang.Throwable -> L6b
            r5 = 1
            int r4 = r4 - r5
            r4 = r4 & r1
            java.lang.Object r6 = r3.get(r4)     // Catch: java.lang.Throwable -> L6b
            la.h r6 = (la.h) r6     // Catch: java.lang.Throwable -> L6b
            r7 = r6
        L22:
            if (r7 == 0) goto L67
            java.lang.Object r8 = r7.getKey()     // Catch: java.lang.Throwable -> L6b
            int r9 = r7.c()     // Catch: java.lang.Throwable -> L6b
            if (r9 != r1) goto L62
            if (r8 == 0) goto L62
            la.z r9 = r2.f296947d     // Catch: java.lang.Throwable -> L6b
            ka.c r9 = r9.f296968h     // Catch: java.lang.Throwable -> L6b
            boolean r8 = r9.c(r11, r8)     // Catch: java.lang.Throwable -> L6b
            if (r8 == 0) goto L62
            java.lang.Object r11 = r7.getValue()     // Catch: java.lang.Throwable -> L6b
            if (r11 == 0) goto L41
            goto L4c
        L41:
            java.lang.Object r1 = r7.getValue()     // Catch: java.lang.Throwable -> L6b
            if (r1 != 0) goto L49
            r1 = r5
            goto L4a
        L49:
            r1 = 0
        L4a:
            if (r1 == 0) goto L67
        L4c:
            int r0 = r2.f296949f     // Catch: java.lang.Throwable -> L6b
            int r0 = r0 + r5
            r2.f296949f = r0     // Catch: java.lang.Throwable -> L6b
            la.h r0 = r2.h(r6, r7)     // Catch: java.lang.Throwable -> L6b
            int r1 = r2.f296948e     // Catch: java.lang.Throwable -> L6b
            int r1 = r1 - r5
            r3.set(r4, r0)     // Catch: java.lang.Throwable -> L6b
            r2.f296948e = r1     // Catch: java.lang.Throwable -> L6b
            r2.unlock()
            r0 = r11
            goto L6a
        L62:
            la.h r7 = r7.b()     // Catch: java.lang.Throwable -> L6b
            goto L22
        L67:
            r2.unlock()
        L6a:
            return r0
        L6b:
            r11 = move-exception
            r2.unlock()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: la.z.remove(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0075, code lost:
    
        return null;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object replace(java.lang.Object r11, java.lang.Object r12) {
        /*
            r10 = this;
            r11.getClass()
            r12.getClass()
            int r0 = r10.b(r11)
            la.m r1 = r10.c(r0)
            r1.lock()
            r1.i()     // Catch: java.lang.Throwable -> L76
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r1.f296951h     // Catch: java.lang.Throwable -> L76
            int r3 = r2.length()     // Catch: java.lang.Throwable -> L76
            r4 = 1
            int r3 = r3 - r4
            r3 = r3 & r0
            java.lang.Object r5 = r2.get(r3)     // Catch: java.lang.Throwable -> L76
            la.h r5 = (la.h) r5     // Catch: java.lang.Throwable -> L76
            r6 = r5
        L24:
            r7 = 0
            if (r6 == 0) goto L72
            java.lang.Object r8 = r6.getKey()     // Catch: java.lang.Throwable -> L76
            int r9 = r6.c()     // Catch: java.lang.Throwable -> L76
            if (r9 != r0) goto L6d
            if (r8 == 0) goto L6d
            la.z r9 = r1.f296947d     // Catch: java.lang.Throwable -> L76
            ka.c r9 = r9.f296968h     // Catch: java.lang.Throwable -> L76
            boolean r8 = r9.c(r11, r8)     // Catch: java.lang.Throwable -> L76
            if (r8 == 0) goto L6d
            java.lang.Object r11 = r6.getValue()     // Catch: java.lang.Throwable -> L76
            if (r11 != 0) goto L60
            java.lang.Object r11 = r6.getValue()     // Catch: java.lang.Throwable -> L76
            if (r11 != 0) goto L4b
            r11 = r4
            goto L4c
        L4b:
            r11 = 0
        L4c:
            if (r11 == 0) goto L72
            int r11 = r1.f296949f     // Catch: java.lang.Throwable -> L76
            int r11 = r11 + r4
            r1.f296949f = r11     // Catch: java.lang.Throwable -> L76
            la.h r11 = r1.h(r5, r6)     // Catch: java.lang.Throwable -> L76
            int r12 = r1.f296948e     // Catch: java.lang.Throwable -> L76
            int r12 = r12 - r4
            r2.set(r3, r11)     // Catch: java.lang.Throwable -> L76
            r1.f296948e = r12     // Catch: java.lang.Throwable -> L76
            goto L72
        L60:
            int r0 = r1.f296949f     // Catch: java.lang.Throwable -> L76
            int r0 = r0 + r4
            r1.f296949f = r0     // Catch: java.lang.Throwable -> L76
            r1.k(r6, r12)     // Catch: java.lang.Throwable -> L76
            r1.unlock()
            r7 = r11
            goto L75
        L6d:
            la.h r6 = r6.b()     // Catch: java.lang.Throwable -> L76
            goto L24
        L72:
            r1.unlock()
        L75:
            return r7
        L76:
            r11 = move-exception
            r1.unlock()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: la.z.replace(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j16 = 0;
        for (int i16 = 0; i16 < this.f296966f.length; i16++) {
            j16 += r0[i16].f296948e;
        }
        if (j16 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j16 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j16;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.f296971n;
        if (collection != null) {
            return collection;
        }
        u uVar = new u(this);
        this.f296971n = uVar;
        return uVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0051, code lost:
    
        if (r2.f296947d.f296969i.b().h().c(r12, r7.getValue()) == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0053, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0059, code lost:
    
        if (r7.getValue() != null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x005b, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x005d, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x005e, code lost:
    
        if (r11 == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0060, code lost:
    
        r2.f296949f++;
        r11 = r2.h(r6, r7);
        r12 = r2.f296948e - 1;
        r3.set(r4, r11);
        r2.f296948e = r12;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean remove(java.lang.Object r11, java.lang.Object r12) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L80
            if (r12 != 0) goto L7
            goto L80
        L7:
            int r1 = r10.b(r11)
            la.m r2 = r10.c(r1)
            r2.lock()
            r2.i()     // Catch: java.lang.Throwable -> L7b
            java.util.concurrent.atomic.AtomicReferenceArray r3 = r2.f296951h     // Catch: java.lang.Throwable -> L7b
            int r4 = r3.length()     // Catch: java.lang.Throwable -> L7b
            r5 = 1
            int r4 = r4 - r5
            r4 = r4 & r1
            java.lang.Object r6 = r3.get(r4)     // Catch: java.lang.Throwable -> L7b
            la.h r6 = (la.h) r6     // Catch: java.lang.Throwable -> L7b
            r7 = r6
        L25:
            if (r7 == 0) goto L77
            java.lang.Object r8 = r7.getKey()     // Catch: java.lang.Throwable -> L7b
            int r9 = r7.c()     // Catch: java.lang.Throwable -> L7b
            if (r9 != r1) goto L72
            if (r8 == 0) goto L72
            la.z r9 = r2.f296947d     // Catch: java.lang.Throwable -> L7b
            ka.c r9 = r9.f296968h     // Catch: java.lang.Throwable -> L7b
            boolean r8 = r9.c(r11, r8)     // Catch: java.lang.Throwable -> L7b
            if (r8 == 0) goto L72
            java.lang.Object r11 = r7.getValue()     // Catch: java.lang.Throwable -> L7b
            la.z r1 = r2.f296947d     // Catch: java.lang.Throwable -> L7b
            la.i r1 = r1.f296969i     // Catch: java.lang.Throwable -> L7b
            la.p r1 = r1.b()     // Catch: java.lang.Throwable -> L7b
            ka.c r1 = r1.h()     // Catch: java.lang.Throwable -> L7b
            boolean r11 = r1.c(r12, r11)     // Catch: java.lang.Throwable -> L7b
            if (r11 == 0) goto L55
            r0 = r5
            goto L60
        L55:
            java.lang.Object r11 = r7.getValue()     // Catch: java.lang.Throwable -> L7b
            if (r11 != 0) goto L5d
            r11 = r5
            goto L5e
        L5d:
            r11 = r0
        L5e:
            if (r11 == 0) goto L77
        L60:
            int r11 = r2.f296949f     // Catch: java.lang.Throwable -> L7b
            int r11 = r11 + r5
            r2.f296949f = r11     // Catch: java.lang.Throwable -> L7b
            la.h r11 = r2.h(r6, r7)     // Catch: java.lang.Throwable -> L7b
            int r12 = r2.f296948e     // Catch: java.lang.Throwable -> L7b
            int r12 = r12 - r5
            r3.set(r4, r11)     // Catch: java.lang.Throwable -> L7b
            r2.f296948e = r12     // Catch: java.lang.Throwable -> L7b
            goto L77
        L72:
            la.h r7 = r7.b()     // Catch: java.lang.Throwable -> L7b
            goto L25
        L77:
            r2.unlock()
            return r0
        L7b:
            r11 = move-exception
            r2.unlock()
            throw r11
        L80:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: la.z.remove(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj3.getClass();
        if (obj2 == null) {
            return false;
        }
        int iB = b(obj);
        m mVarC = c(iB);
        mVarC.lock();
        try {
            mVarC.i();
            AtomicReferenceArray atomicReferenceArray = mVarC.f296951h;
            int length = (atomicReferenceArray.length() - 1) & iB;
            h hVar = (h) atomicReferenceArray.get(length);
            h hVarB = hVar;
            while (true) {
                if (hVarB == null) {
                    break;
                }
                Object key = hVarB.getKey();
                if (hVarB.c() == iB && key != null && mVarC.f296947d.f296968h.c(obj, key)) {
                    Object value = hVarB.getValue();
                    if (value == null) {
                        if (hVarB.getValue() == null) {
                            mVarC.f296949f++;
                            h hVarH = mVarC.h(hVar, hVarB);
                            int i16 = mVarC.f296948e - 1;
                            atomicReferenceArray.set(length, hVarH);
                            mVarC.f296948e = i16;
                        }
                    } else if (mVarC.f296947d.f296969i.b().h().c(obj2, value)) {
                        mVarC.f296949f++;
                        mVarC.k(hVarB, obj3);
                        return true;
                    }
                } else {
                    hVarB = hVarB.b();
                }
            }
            return false;
        } finally {
            mVarC.unlock();
        }
    }
}
