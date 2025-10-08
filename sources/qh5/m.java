package qh5;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes14.dex */
public final class m implements Map, Serializable, ei5.f {

    /* renamed from: t */
    public static final m f337164t;

    /* renamed from: d */
    public Object[] f337165d;

    /* renamed from: e */
    public Object[] f337166e;

    /* renamed from: f */
    public int[] f337167f;

    /* renamed from: g */
    public int[] f337168g;

    /* renamed from: h */
    public int f337169h;

    /* renamed from: i */
    public int f337170i;

    /* renamed from: m */
    public int f337171m;

    /* renamed from: n */
    public int f337172n;

    /* renamed from: o */
    public int f337173o;

    /* renamed from: p */
    public o f337174p;

    /* renamed from: q */
    public p f337175q;

    /* renamed from: r */
    public n f337176r;

    /* renamed from: s */
    public boolean f337177s;

    static {
        new g(null);
        m mVar = new m(0);
        mVar.f337177s = true;
        f337164t = mVar;
    }

    public m() {
        this(8);
    }

    public final int b(Object obj) {
        c();
        while (true) {
            int i16 = i(obj);
            int i17 = this.f337169h * 2;
            int length = this.f337168g.length / 2;
            if (i17 > length) {
                i17 = length;
            }
            int i18 = 0;
            while (true) {
                int[] iArr = this.f337168g;
                int i19 = iArr[i16];
                if (i19 <= 0) {
                    int i26 = this.f337170i;
                    Object[] objArr = this.f337165d;
                    if (i26 < objArr.length) {
                        int i27 = i26 + 1;
                        this.f337170i = i27;
                        objArr[i26] = obj;
                        this.f337167f[i26] = i16;
                        iArr[i16] = i27;
                        this.f337173o++;
                        this.f337172n++;
                        if (i18 > this.f337169h) {
                            this.f337169h = i18;
                        }
                        return i26;
                    }
                    g(1);
                } else {
                    if (kotlin.jvm.internal.o.b(this.f337165d[i19 - 1], obj)) {
                        return -i19;
                    }
                    i18++;
                    if (i18 > i17) {
                        j(this.f337168g.length * 2);
                        break;
                    }
                    i16 = i16 == 0 ? this.f337168g.length - 1 : i16 - 1;
                }
            }
        }
    }

    public final void c() {
        if (this.f337177s) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public void clear() {
        c();
        int i16 = this.f337170i - 1;
        if (i16 >= 0) {
            int i17 = 0;
            while (true) {
                int[] iArr = this.f337167f;
                int i18 = iArr[i17];
                if (i18 >= 0) {
                    this.f337168g[i18] = 0;
                    iArr[i17] = -1;
                }
                if (i17 == i16) {
                    break;
                } else {
                    i17++;
                }
            }
        }
        f.d(this.f337165d, 0, this.f337170i);
        Object[] objArr = this.f337166e;
        if (objArr != null) {
            f.d(objArr, 0, this.f337170i);
        }
        this.f337173o = 0;
        this.f337170i = 0;
        this.f337172n++;
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return h(obj) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        int i16;
        int i17 = this.f337170i;
        while (true) {
            i16 = -1;
            i17--;
            if (i17 < 0) {
                break;
            }
            if (this.f337167f[i17] >= 0) {
                Object[] objArr = this.f337166e;
                kotlin.jvm.internal.o.d(objArr);
                if (kotlin.jvm.internal.o.b(objArr[i17], obj)) {
                    i16 = i17;
                    break;
                }
            }
        }
        return i16 >= 0;
    }

    public final void d(boolean z16) {
        int i16;
        Object[] objArr = this.f337166e;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            i16 = this.f337170i;
            if (i17 >= i16) {
                break;
            }
            int[] iArr = this.f337167f;
            int i19 = iArr[i17];
            if (i19 >= 0) {
                Object[] objArr2 = this.f337165d;
                objArr2[i18] = objArr2[i17];
                if (objArr != null) {
                    objArr[i18] = objArr[i17];
                }
                if (z16) {
                    iArr[i18] = i19;
                    this.f337168g[i19] = i18 + 1;
                }
                i18++;
            }
            i17++;
        }
        f.d(this.f337165d, i18, i16);
        if (objArr != null) {
            f.d(objArr, i18, this.f337170i);
        }
        this.f337170i = i18;
    }

    public final boolean e(Collection m16) {
        kotlin.jvm.internal.o.g(m16, "m");
        for (Object obj : m16) {
            if (obj != null) {
                try {
                    if (!f((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        n nVar = this.f337176r;
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = new n(this);
        this.f337176r = nVar2;
        return nVar2;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f337173o == map.size() && e(map.entrySet())) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(Map.Entry entry) {
        kotlin.jvm.internal.o.g(entry, "entry");
        int iH = h(entry.getKey());
        if (iH < 0) {
            return false;
        }
        Object[] objArr = this.f337166e;
        kotlin.jvm.internal.o.d(objArr);
        return kotlin.jvm.internal.o.b(objArr[iH], entry.getValue());
    }

    public final void g(int i16) {
        Object[] objArrCopyOf;
        Object[] objArr = this.f337165d;
        int length = objArr.length;
        int i17 = this.f337170i;
        int i18 = length - i17;
        int i19 = i17 - this.f337173o;
        if (i18 < i16 && i18 + i19 >= i16 && i19 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i26 = i17 + i16;
        if (i26 < 0) {
            throw new OutOfMemoryError();
        }
        if (i26 > objArr.length) {
            int length2 = objArr.length;
            int i27 = length2 + (length2 >> 1);
            if (i27 - i26 < 0) {
                i27 = i26;
            }
            if (i27 - 2147483639 > 0) {
                i27 = i26 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i27);
            kotlin.jvm.internal.o.f(objArrCopyOf2, "copyOf(...)");
            this.f337165d = objArrCopyOf2;
            Object[] objArr2 = this.f337166e;
            if (objArr2 != null) {
                objArrCopyOf = Arrays.copyOf(objArr2, i27);
                kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(...)");
            } else {
                objArrCopyOf = null;
            }
            this.f337166e = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(this.f337167f, i27);
            kotlin.jvm.internal.o.f(iArrCopyOf, "copyOf(...)");
            this.f337167f = iArrCopyOf;
            int iHighestOneBit = Integer.highestOneBit((i27 >= 1 ? i27 : 1) * 3);
            if (iHighestOneBit > this.f337168g.length) {
                j(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int iH = h(obj);
        if (iH < 0) {
            return null;
        }
        Object[] objArr = this.f337166e;
        kotlin.jvm.internal.o.d(objArr);
        return objArr[iH];
    }

    public final int h(Object obj) {
        int i16 = i(obj);
        int i17 = this.f337169h;
        while (true) {
            int i18 = this.f337168g[i16];
            if (i18 == 0) {
                return -1;
            }
            if (i18 > 0) {
                int i19 = i18 - 1;
                if (kotlin.jvm.internal.o.b(this.f337165d[i19], obj)) {
                    return i19;
                }
            }
            i17--;
            if (i17 < 0) {
                return -1;
            }
            i16 = i16 == 0 ? this.f337168g.length - 1 : i16 - 1;
        }
    }

    @Override // java.util.Map
    public int hashCode() {
        h hVar = new h(this);
        int i16 = 0;
        while (hVar.hasNext()) {
            int i17 = hVar.f337161e;
            m mVar = hVar.f337160d;
            if (i17 >= mVar.f337170i) {
                throw new NoSuchElementException();
            }
            hVar.f337161e = i17 + 1;
            hVar.f337162f = i17;
            Object obj = mVar.f337165d[i17];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = mVar.f337166e;
            kotlin.jvm.internal.o.d(objArr);
            Object obj2 = objArr[hVar.f337162f];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            hVar.c();
            i16 += iHashCode ^ iHashCode2;
        }
        return i16;
    }

    public final int i(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f337171m;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f337173o == 0;
    }

    public final void j(int i16) {
        boolean z16;
        this.f337172n++;
        if (this.f337170i > this.f337173o) {
            d(false);
        }
        this.f337168g = new int[i16];
        this.f337171m = Integer.numberOfLeadingZeros(i16) + 1;
        int i17 = 0;
        while (i17 < this.f337170i) {
            int i18 = i17 + 1;
            int i19 = i(this.f337165d[i17]);
            int i26 = this.f337169h;
            while (true) {
                int[] iArr = this.f337168g;
                if (iArr[i19] == 0) {
                    iArr[i19] = i18;
                    this.f337167f[i17] = i19;
                    z16 = true;
                    break;
                } else {
                    i26--;
                    if (i26 < 0) {
                        z16 = false;
                        break;
                    }
                    i19 = i19 == 0 ? iArr.length - 1 : i19 - 1;
                }
            }
            if (!z16) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i17 = i18;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[LOOP:0: B:43:0x0024->B:67:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(int r12) {
        /*
            r11 = this;
            java.lang.Object[] r0 = r11.f337165d
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.o.g(r0, r1)
            r1 = 0
            r0[r12] = r1
            java.lang.Object[] r0 = r11.f337166e
            if (r0 == 0) goto L10
            r0[r12] = r1
        L10:
            int[] r0 = r11.f337167f
            r0 = r0[r12]
            int r1 = r11.f337169h
            int r1 = r1 * 2
            int[] r2 = r11.f337168g
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L20
            r1 = r2
        L20:
            r2 = 0
            r3 = r1
            r4 = r2
            r1 = r0
        L24:
            int r5 = r0 + (-1)
            r6 = -1
            if (r0 != 0) goto L2e
            int[] r0 = r11.f337168g
            int r0 = r0.length
            int r0 = r0 + r6
            goto L2f
        L2e:
            r0 = r5
        L2f:
            int r4 = r4 + 1
            int r5 = r11.f337169h
            if (r4 <= r5) goto L3a
            int[] r0 = r11.f337168g
            r0[r1] = r2
            goto L69
        L3a:
            int[] r5 = r11.f337168g
            r7 = r5[r0]
            if (r7 != 0) goto L43
            r5[r1] = r2
            goto L69
        L43:
            if (r7 >= 0) goto L48
            r5[r1] = r6
            goto L60
        L48:
            java.lang.Object[] r5 = r11.f337165d
            int r8 = r7 + (-1)
            r5 = r5[r8]
            int r5 = r11.i(r5)
            int r5 = r5 - r0
            int[] r9 = r11.f337168g
            int r10 = r9.length
            int r10 = r10 + r6
            r5 = r5 & r10
            if (r5 < r4) goto L62
            r9[r1] = r7
            int[] r4 = r11.f337167f
            r4[r8] = r1
        L60:
            r1 = r0
            r4 = r2
        L62:
            int r3 = r3 + r6
            if (r3 >= 0) goto L24
            int[] r0 = r11.f337168g
            r0[r1] = r6
        L69:
            int[] r0 = r11.f337167f
            r0[r12] = r6
            int r12 = r11.f337173o
            int r12 = r12 + r6
            r11.f337173o = r12
            int r12 = r11.f337172n
            int r12 = r12 + 1
            r11.f337172n = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qh5.m.k(int):void");
    }

    @Override // java.util.Map
    public final Set keySet() {
        o oVar = this.f337174p;
        if (oVar != null) {
            return oVar;
        }
        o oVar2 = new o(this);
        this.f337174p = oVar2;
        return oVar2;
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        c();
        int iB = b(obj);
        Object[] objArrC = this.f337166e;
        if (objArrC == null) {
            objArrC = f.c(this.f337165d.length);
            this.f337166e = objArrC;
        }
        if (iB >= 0) {
            objArrC[iB] = obj2;
            return null;
        }
        int i16 = (-iB) - 1;
        Object obj3 = objArrC[i16];
        objArrC[i16] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public void putAll(Map from) {
        kotlin.jvm.internal.o.g(from, "from");
        c();
        Set<Map.Entry> setEntrySet = from.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        g(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iB = b(entry.getKey());
            Object[] objArrC = this.f337166e;
            if (objArrC == null) {
                objArrC = f.c(this.f337165d.length);
                this.f337166e = objArrC;
            }
            if (iB >= 0) {
                objArrC[iB] = entry.getValue();
            } else {
                int i16 = (-iB) - 1;
                if (!kotlin.jvm.internal.o.b(entry.getValue(), objArrC[i16])) {
                    objArrC[i16] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        c();
        int iH = h(obj);
        if (iH < 0) {
            return null;
        }
        Object[] objArr = this.f337166e;
        kotlin.jvm.internal.o.d(objArr);
        Object obj2 = objArr[iH];
        k(iH);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f337173o;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder((this.f337173o * 3) + 2);
        sb6.append("{");
        h hVar = new h(this);
        int i16 = 0;
        while (hVar.hasNext()) {
            if (i16 > 0) {
                sb6.append(", ");
            }
            int i17 = hVar.f337161e;
            m mVar = hVar.f337160d;
            if (i17 >= mVar.f337170i) {
                throw new NoSuchElementException();
            }
            hVar.f337161e = i17 + 1;
            hVar.f337162f = i17;
            Object obj = mVar.f337165d[i17];
            if (obj == mVar) {
                sb6.append("(this Map)");
            } else {
                sb6.append(obj);
            }
            sb6.append('=');
            Object[] objArr = mVar.f337166e;
            kotlin.jvm.internal.o.d(objArr);
            Object obj2 = objArr[hVar.f337162f];
            if (obj2 == mVar) {
                sb6.append("(this Map)");
            } else {
                sb6.append(obj2);
            }
            hVar.c();
            i16++;
        }
        sb6.append("}");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final Collection values() {
        p pVar = this.f337175q;
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p(this);
        this.f337175q = pVar2;
        return pVar2;
    }

    public m(int i16) {
        Object[] objArrC = f.c(i16);
        int[] iArr = new int[i16];
        int iHighestOneBit = Integer.highestOneBit((i16 < 1 ? 1 : i16) * 3);
        this.f337165d = objArrC;
        this.f337166e = null;
        this.f337167f = iArr;
        this.f337168g = new int[iHighestOneBit];
        this.f337169h = 2;
        this.f337170i = 0;
        this.f337171m = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }
}
