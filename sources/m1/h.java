package m1;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.o;
import ph5.v;

/* loaded from: classes12.dex */
public final class h extends ph5.l implements l1.d {

    /* renamed from: d */
    public l1.e f301906d;

    /* renamed from: e */
    public Object[] f301907e;

    /* renamed from: f */
    public Object[] f301908f;

    /* renamed from: g */
    public int f301909g;

    /* renamed from: h */
    public p1.d f301910h;

    /* renamed from: i */
    public Object[] f301911i;

    /* renamed from: m */
    public Object[] f301912m;

    /* renamed from: n */
    public int f301913n;

    /* JADX WARN: Multi-variable type inference failed */
    public h(l1.e vector, Object[] objArr, Object[] vectorTail, int i16) {
        o.g(vector, "vector");
        o.g(vectorTail, "vectorTail");
        this.f301906d = vector;
        this.f301907e = objArr;
        this.f301908f = vectorTail;
        this.f301909g = i16;
        this.f301910h = new p1.d();
        this.f301911i = objArr;
        this.f301912m = vectorTail;
        this.f301913n = ((ph5.b) vector).d();
    }

    public final void D(Object[] objArr, int i16, int i17) {
        if (i17 == 0) {
            this.f301911i = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f301912m = objArr;
            this.f301913n = i16;
            this.f301909g = i17;
            return;
        }
        e eVar = new e(null);
        o.d(objArr);
        Object[] objArrX = x(objArr, i17, i16, eVar);
        o.d(objArrX);
        Object obj = eVar.f301900a;
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        }
        this.f301912m = (Object[]) obj;
        this.f301913n = i16;
        if (objArrX[1] == null) {
            this.f301911i = (Object[]) objArrX[0];
            this.f301909g = i17 - 5;
        } else {
            this.f301911i = objArrX;
            this.f301909g = i17;
        }
    }

    public final Object[] E(Object[] objArr, int i16, int i17, Iterator it) {
        if (!it.hasNext()) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(i17 >= 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (i17 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrP = p(objArr);
        int i18 = (i16 >> i17) & 31;
        int i19 = i17 - 5;
        objArrP[i18] = E((Object[]) objArrP[i18], i16, i19, it);
        while (true) {
            i18++;
            if (i18 >= 32 || !it.hasNext()) {
                break;
            }
            objArrP[i18] = E((Object[]) objArrP[i18], 0, i19, it);
        }
        return objArrP;
    }

    public final Object[] F(Object[] objArr, int i16, Object[][] objArr2) {
        Iterator itA = kotlin.jvm.internal.c.a(objArr2);
        int i17 = i16 >> 5;
        int i18 = this.f301909g;
        Object[] objArrE = i17 < (1 << i18) ? E(objArr, i16, i18, itA) : p(objArr);
        while (((kotlin.jvm.internal.b) itA).hasNext()) {
            this.f301909g += 5;
            objArrE = s(objArrE);
            int i19 = this.f301909g;
            E(objArrE, 1 << i19, i19, itA);
        }
        return objArrE;
    }

    public final void G(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int iD = d() >> 5;
        int i16 = this.f301909g;
        if (iD > (1 << i16)) {
            this.f301911i = H(s(objArr), objArr2, this.f301909g + 5);
            this.f301912m = objArr3;
            this.f301909g += 5;
            this.f301913n = d() + 1;
            return;
        }
        if (objArr == null) {
            this.f301911i = objArr2;
            this.f301912m = objArr3;
            this.f301913n = d() + 1;
        } else {
            this.f301911i = H(objArr, objArr2, i16);
            this.f301912m = objArr3;
            this.f301913n = d() + 1;
        }
    }

    public final Object[] H(Object[] objArr, Object[] objArr2, int i16) {
        int iD = ((d() - 1) >> i16) & 31;
        Object[] objArrP = p(objArr);
        if (i16 == 5) {
            objArrP[iD] = objArr2;
        } else {
            objArrP[iD] = H((Object[]) objArrP[iD], objArr2, i16 - 5);
        }
        return objArrP;
    }

    public final int I(di5.l lVar, Object[] objArr, int i16, int i17, e eVar, List list, List list2) {
        if (n(objArr)) {
            list.add(objArr);
        }
        Object obj = eVar.f301900a;
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        }
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrR = objArr2;
        for (int i18 = 0; i18 < i16; i18++) {
            Object obj2 = objArr[i18];
            if (!((Boolean) lVar.invoke(obj2)).booleanValue()) {
                if (i17 == 32) {
                    objArrR = list.isEmpty() ^ true ? (Object[]) list.remove(list.size() - 1) : r();
                    i17 = 0;
                }
                objArrR[i17] = obj2;
                i17++;
            }
        }
        eVar.f301900a = objArrR;
        if (objArr2 != objArrR) {
            list2.add(objArr2);
        }
        return i17;
    }

    public final int J(di5.l lVar, Object[] objArr, int i16, e eVar) {
        Object[] objArrP = objArr;
        int i17 = i16;
        boolean z16 = false;
        for (int i18 = 0; i18 < i16; i18++) {
            Object obj = objArr[i18];
            if (((Boolean) lVar.invoke(obj)).booleanValue()) {
                if (!z16) {
                    objArrP = p(objArr);
                    z16 = true;
                    i17 = i18;
                }
            } else if (z16) {
                objArrP[i17] = obj;
                i17++;
            }
        }
        eVar.f301900a = objArrP;
        return i17;
    }

    public final int K(di5.l lVar, int i16, e eVar) {
        int iJ = J(lVar, this.f301912m, i16, eVar);
        if (iJ == i16) {
            return i16;
        }
        Object obj = eVar.f301900a;
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        }
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iJ, i16, (Object) null);
        this.f301912m = objArr;
        this.f301913n = d() - (i16 - iJ);
        return iJ;
    }

    public final boolean L(di5.l predicate) {
        Object[] objArrE;
        o.g(predicate, "predicate");
        int iR = R();
        Object[] objArrW = null;
        e eVar = new e(null);
        boolean z16 = false;
        if (this.f301911i != null) {
            ListIterator listIteratorO = o(0);
            int i16 = 32;
            int iJ = 32;
            while (iJ == 32 && ((a) listIteratorO).hasNext()) {
                iJ = J(predicate, (Object[]) listIteratorO.next(), 32, eVar);
            }
            if (iJ == 32) {
                int iK = K(predicate, iR, eVar);
                if (iK == 0) {
                    D(this.f301911i, d(), this.f301909g);
                }
                if (iK != iR) {
                }
            } else {
                a aVar = (a) listIteratorO;
                int i17 = (aVar.f301896d - 1) << 5;
                ArrayList arrayList = new ArrayList();
                List arrayList2 = new ArrayList();
                int I = iJ;
                while (aVar.hasNext()) {
                    I = I(predicate, (Object[]) listIteratorO.next(), 32, I, eVar, arrayList2, arrayList);
                    i16 = i16;
                    i17 = i17;
                    aVar = aVar;
                }
                int i18 = i17;
                int i19 = i16;
                int I2 = I(predicate, this.f301912m, iR, I, eVar, arrayList2, arrayList);
                Object obj = eVar.f301900a;
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                }
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, I2, i19, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrE = this.f301911i;
                    o.d(objArrE);
                } else {
                    objArrE = E(this.f301911i, i18, this.f301909g, arrayList.iterator());
                }
                int size = i18 + (arrayList.size() << 5);
                if (!((size & 31) == 0)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (size != 0) {
                    int i26 = size - 1;
                    while (true) {
                        int i27 = this.f301909g;
                        if ((i26 >> i27) != 0) {
                            objArrW = w(objArrE, i26, i27);
                            break;
                        }
                        this.f301909g = i27 - 5;
                        Object[] objArr2 = objArrE[0];
                        if (objArr2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        }
                        objArrE = objArr2;
                    }
                } else {
                    this.f301909g = 0;
                }
                this.f301911i = objArrW;
                this.f301912m = objArr;
                this.f301913n = size + I2;
            }
            z16 = true;
        } else if (K(predicate, iR, eVar) != iR) {
            z16 = true;
        }
        if (z16) {
            ((AbstractList) this).modCount++;
        }
        return z16;
    }

    public final Object[] M(Object[] objArr, int i16, int i17, e eVar) {
        int i18 = (i17 >> i16) & 31;
        if (i16 == 0) {
            Object obj = objArr[i18];
            Object[] objArrP = p(objArr);
            v.k(objArr, objArrP, i18, i18 + 1, 32);
            objArrP[31] = eVar.f301900a;
            eVar.f301900a = obj;
            return objArrP;
        }
        int iO = objArr[31] == null ? 31 & ((O() - 1) >> i16) : 31;
        Object[] objArrP2 = p(objArr);
        int i19 = i16 - 5;
        int i26 = i18 + 1;
        if (i26 <= iO) {
            while (true) {
                Object obj2 = objArrP2[iO];
                if (obj2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                }
                objArrP2[iO] = M((Object[]) obj2, i19, 0, eVar);
                if (iO == i26) {
                    break;
                }
                iO--;
            }
        }
        Object obj3 = objArrP2[i18];
        if (obj3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        }
        objArrP2[i18] = M((Object[]) obj3, i19, i17, eVar);
        return objArrP2;
    }

    public final Object N(Object[] objArr, int i16, int i17, int i18) {
        int iD = d() - i16;
        if (iD == 1) {
            Object obj = this.f301912m[0];
            D(objArr, i16, i17);
            return obj;
        }
        Object[] objArr2 = this.f301912m;
        Object obj2 = objArr2[i18];
        Object[] objArrP = p(objArr2);
        v.k(objArr2, objArrP, i18, i18 + 1, iD);
        objArrP[iD - 1] = null;
        this.f301911i = objArr;
        this.f301912m = objArrP;
        this.f301913n = (i16 + iD) - 1;
        this.f301909g = i17;
        return obj2;
    }

    public final int O() {
        if (d() <= 32) {
            return 0;
        }
        return (d() - 1) & (-32);
    }

    public final Object[] P(Object[] objArr, int i16, int i17, Object obj, e eVar) {
        int i18 = (i17 >> i16) & 31;
        Object[] objArrP = p(objArr);
        if (i16 == 0) {
            if (objArrP != objArr) {
                ((AbstractList) this).modCount++;
            }
            eVar.f301900a = objArrP[i18];
            objArrP[i18] = obj;
            return objArrP;
        }
        Object obj2 = objArrP[i18];
        if (obj2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        }
        objArrP[i18] = P((Object[]) obj2, i16 - 5, i17, obj, eVar);
        return objArrP;
    }

    public final void Q(Collection collection, int i16, Object[] objArr, int i17, Object[][] objArr2, int i18, Object[] objArr3) {
        Object[] objArrR;
        if (!(i18 >= 1)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Object[] objArrP = p(objArr);
        objArr2[0] = objArrP;
        int i19 = i16 & 31;
        int size = ((i16 + collection.size()) - 1) & 31;
        int i26 = (i17 - i19) + size;
        if (i26 < 32) {
            v.k(objArrP, objArr3, size + 1, i19, i17);
        } else {
            int i27 = (i26 - 32) + 1;
            if (i18 == 1) {
                objArrR = objArrP;
            } else {
                objArrR = r();
                i18--;
                objArr2[i18] = objArrR;
            }
            int i28 = i17 - i27;
            v.k(objArrP, objArr3, 0, i28, i17);
            v.k(objArrP, objArrR, size + 1, i19, i28);
            objArr3 = objArrR;
        }
        Iterator it = collection.iterator();
        h(objArrP, i19, it);
        for (int i29 = 1; i29 < i18; i29++) {
            Object[] objArrR2 = r();
            h(objArrR2, 0, it);
            objArr2[i29] = objArrR2;
        }
        h(objArr3, 0, it);
    }

    public final int R() {
        int i16 = this.f301913n;
        return i16 <= 32 ? i16 : i16 - ((i16 - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        p1.c.b(i16, d());
        if (i16 == d()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iO = O();
        if (i16 >= iO) {
            m(this.f301911i, i16 - iO, obj);
            return;
        }
        e eVar = new e(null);
        Object[] objArr = this.f301911i;
        o.d(objArr);
        m(l(objArr, this.f301909g, i16, obj, eVar), 0, eVar.f301900a);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i16, Collection elements) {
        Object[] objArrR;
        o.g(elements, "elements");
        p1.c.b(i16, this.f301913n);
        if (i16 == this.f301913n) {
            return addAll(elements);
        }
        if (elements.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i17 = (i16 >> 5) << 5;
        int size = (((this.f301913n - i17) + elements.size()) - 1) / 32;
        if (size == 0) {
            int i18 = i16 & 31;
            int size2 = ((elements.size() + i16) - 1) & 31;
            Object[] objArr = this.f301912m;
            Object[] objArrP = p(objArr);
            v.k(objArr, objArrP, size2 + 1, i18, R());
            h(objArrP, i18, elements.iterator());
            this.f301912m = objArrP;
            this.f301913n += elements.size();
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iR = R();
        int size3 = this.f301913n + elements.size();
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i16 >= O()) {
            objArrR = r();
            Q(elements, i16, this.f301912m, iR, objArr2, size, objArrR);
        } else if (size3 > iR) {
            int i19 = size3 - iR;
            objArrR = q(this.f301912m, i19);
            k(elements, i16, i19, objArr2, size, objArrR);
        } else {
            Object[] objArr3 = this.f301912m;
            objArrR = r();
            int i26 = iR - size3;
            v.k(objArr3, objArrR, 0, i26, iR);
            int i27 = 32 - i26;
            Object[] objArrQ = q(this.f301912m, i27);
            int i28 = size - 1;
            objArr2[i28] = objArrQ;
            k(elements, i16, i27, objArr2, i28, objArrQ);
        }
        this.f301911i = F(this.f301911i, i17, objArr2);
        this.f301912m = objArrR;
        this.f301913n += elements.size();
        return true;
    }

    @Override // ph5.l
    public int d() {
        return this.f301913n;
    }

    @Override // ph5.l
    public Object e(int i16) {
        p1.c.a(i16, d());
        ((AbstractList) this).modCount++;
        int iO = O();
        if (i16 >= iO) {
            return N(this.f301911i, iO, this.f301909g, i16 - iO);
        }
        e eVar = new e(this.f301912m[0]);
        Object[] objArr = this.f301911i;
        o.d(objArr);
        N(M(objArr, this.f301909g, i16, eVar), iO, this.f301909g, 0);
        return eVar.f301900a;
    }

    public l1.e g() {
        l1.e fVar;
        Object[] objArr = this.f301911i;
        if (objArr == this.f301907e && this.f301912m == this.f301908f) {
            fVar = this.f301906d;
        } else {
            this.f301910h = new p1.d();
            this.f301907e = objArr;
            Object[] objArr2 = this.f301912m;
            this.f301908f = objArr2;
            if (objArr == null) {
                if (objArr2.length == 0) {
                    fVar = l.f301921f;
                } else {
                    Object[] objArrCopyOf = Arrays.copyOf(this.f301912m, d());
                    o.f(objArrCopyOf, "copyOf(this, newSize)");
                    fVar = new l(objArrCopyOf);
                }
            } else {
                o.d(objArr);
                fVar = new f(objArr, this.f301912m, d(), this.f301909g);
            }
        }
        this.f301906d = fVar;
        return fVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        Object[] objArr;
        p1.c.a(i16, d());
        if (O() <= i16) {
            objArr = this.f301912m;
        } else {
            objArr = this.f301911i;
            o.d(objArr);
            for (int i17 = this.f301909g; i17 > 0; i17 -= 5) {
                Object obj = objArr[(i16 >> i17) & 31];
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                }
                objArr = (Object[]) obj;
            }
        }
        return objArr[i16 & 31];
    }

    public final Object[] h(Object[] objArr, int i16, Iterator it) {
        while (i16 < 32 && it.hasNext()) {
            objArr[i16] = it.next();
            i16++;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    public final int j() {
        return ((AbstractList) this).modCount;
    }

    public final void k(Collection collection, int i16, int i17, Object[][] objArr, int i18, Object[] objArr2) {
        Object[] objArr3;
        Object[] objArr4 = this.f301911i;
        if (objArr4 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        int i19 = i16 >> 5;
        if (objArr4 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        ListIterator listIteratorO = o(O() >> 5);
        Object[] objArrQ = objArr2;
        int i26 = i18;
        while (((a) listIteratorO).f301896d - 1 != i19) {
            Object[] objArr5 = (Object[]) listIteratorO.previous();
            v.k(objArr5, objArrQ, 0, 32 - i17, 32);
            objArrQ = q(objArr5, i17);
            i26--;
            objArr[i26] = objArrQ;
        }
        Object[] objArr6 = (Object[]) listIteratorO.previous();
        int iO = i18 - (((O() >> 5) - 1) - i19);
        if (iO < i18) {
            Object[] objArr7 = objArr[iO];
            o.d(objArr7);
            objArr3 = objArr7;
        } else {
            objArr3 = objArr2;
        }
        Q(collection, i16, objArr6, 32, objArr, iO, objArr3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0053, code lost:
    
        return r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object[] l(java.lang.Object[] r9, int r10, int r11, java.lang.Object r12, m1.e r13) {
        /*
            r8 = this;
            int r0 = r11 >> r10
            r1 = 31
            r0 = r0 & r1
            if (r10 != 0) goto L17
            r10 = r9[r1]
            r13.f301900a = r10
            java.lang.Object[] r10 = r8.p(r9)
            int r11 = r0 + 1
            ph5.v.k(r9, r10, r11, r0, r1)
            r10[r0] = r12
            return r10
        L17:
            java.lang.Object[] r9 = r8.p(r9)
            int r10 = r10 + (-5)
            r1 = r9[r0]
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            if (r1 == 0) goto L54
            r2 = r1
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r1 = r8
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            java.lang.Object[] r11 = r1.l(r2, r3, r4, r5, r6)
            r9[r0] = r11
        L31:
            int r0 = r0 + 1
            r11 = 32
            if (r0 >= r11) goto L53
            r11 = r9[r0]
            if (r11 == 0) goto L53
            if (r11 == 0) goto L4d
            r2 = r11
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r4 = 0
            java.lang.Object r5 = r13.f301900a
            r1 = r8
            r3 = r10
            r6 = r13
            java.lang.Object[] r11 = r1.l(r2, r3, r4, r5, r6)
            r9[r0] = r11
            goto L31
        L4d:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException
            r9.<init>(r7)
            throw r9
        L53:
            return r9
        L54:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException
            r9.<init>(r7)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.h.l(java.lang.Object[], int, int, java.lang.Object, m1.e):java.lang.Object[]");
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i16) {
        p1.c.b(i16, d());
        return new j(this, i16);
    }

    public final void m(Object[] objArr, int i16, Object obj) {
        int iR = R();
        Object[] objArrP = p(this.f301912m);
        if (iR < 32) {
            v.k(this.f301912m, objArrP, i16 + 1, i16, iR);
            objArrP[i16] = obj;
            this.f301911i = objArr;
            this.f301912m = objArrP;
            this.f301913n = d() + 1;
            return;
        }
        Object[] objArr2 = this.f301912m;
        Object obj2 = objArr2[31];
        v.k(objArr2, objArrP, i16 + 1, i16, 31);
        objArrP[i16] = obj;
        G(objArr, objArrP, s(obj2));
    }

    public final boolean n(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f301910h;
    }

    public final ListIterator o(int i16) {
        if (this.f301911i == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        int iO = O() >> 5;
        p1.c.b(i16, iO);
        int i17 = this.f301909g;
        if (i17 == 0) {
            Object[] objArr = this.f301911i;
            o.d(objArr);
            return new k(objArr, i16);
        }
        Object[] objArr2 = this.f301911i;
        o.d(objArr2);
        return new m(objArr2, i16, iO, i17 / 5);
    }

    public final Object[] p(Object[] objArr) {
        if (objArr == null) {
            return r();
        }
        if (n(objArr)) {
            return objArr;
        }
        Object[] objArrR = r();
        int length = objArr.length;
        v.o(objArr, objArrR, 0, 0, length > 32 ? 32 : length, 6, null);
        return objArrR;
    }

    public final Object[] q(Object[] objArr, int i16) {
        if (n(objArr)) {
            v.k(objArr, objArr, i16, 0, 32 - i16);
            return objArr;
        }
        Object[] objArrR = r();
        v.k(objArr, objArrR, i16, 0, 32 - i16);
        return objArrR;
    }

    public final Object[] r() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f301910h;
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection elements) {
        o.g(elements, "elements");
        return L(new g(elements));
    }

    public final Object[] s(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f301910h;
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i16, Object obj) {
        p1.c.a(i16, d());
        if (O() > i16) {
            e eVar = new e(null);
            Object[] objArr = this.f301911i;
            o.d(objArr);
            this.f301911i = P(objArr, this.f301909g, i16, obj, eVar);
            return eVar.f301900a;
        }
        Object[] objArrP = p(this.f301912m);
        if (objArrP != this.f301912m) {
            ((AbstractList) this).modCount++;
        }
        int i17 = i16 & 31;
        Object obj2 = objArrP[i17];
        objArrP[i17] = obj;
        this.f301912m = objArrP;
        return obj2;
    }

    public final Object[] w(Object[] objArr, int i16, int i17) {
        if (!(i17 >= 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (i17 == 0) {
            return objArr;
        }
        int i18 = (i16 >> i17) & 31;
        Object obj = objArr[i18];
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        }
        Object objW = w((Object[]) obj, i16, i17 - 5);
        if (i18 < 31) {
            int i19 = i18 + 1;
            if (objArr[i19] != null) {
                if (n(objArr)) {
                    Arrays.fill(objArr, i19, 32, (Object) null);
                }
                Object[] objArrR = r();
                v.k(objArr, objArrR, 0, 0, i19);
                objArr = objArrR;
            }
        }
        if (objW == objArr[i18]) {
            return objArr;
        }
        Object[] objArrP = p(objArr);
        objArrP[i18] = objW;
        return objArrP;
    }

    public final Object[] x(Object[] objArr, int i16, int i17, e eVar) {
        Object[] objArrX;
        int i18 = ((i17 - 1) >> i16) & 31;
        if (i16 == 5) {
            eVar.f301900a = objArr[i18];
            objArrX = null;
        } else {
            Object obj = objArr[i18];
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            }
            objArrX = x((Object[]) obj, i16 - 5, i17, eVar);
        }
        if (objArrX == null && i18 == 0) {
            return null;
        }
        Object[] objArrP = p(objArr);
        objArrP[i18] = objArrX;
        return objArrP;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iR = R();
        if (iR < 32) {
            Object[] objArrP = p(this.f301912m);
            objArrP[iR] = obj;
            this.f301912m = objArrP;
            this.f301913n = d() + 1;
        } else {
            G(this.f301911i, this.f301912m, s(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        o.g(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iR = R();
        Iterator it = elements.iterator();
        if (32 - iR >= elements.size()) {
            Object[] objArrP = p(this.f301912m);
            h(objArrP, iR, it);
            this.f301912m = objArrP;
            this.f301913n = d() + elements.size();
        } else {
            int size = ((elements.size() + iR) - 1) / 32;
            Object[][] objArr = new Object[size][];
            Object[] objArrP2 = p(this.f301912m);
            h(objArrP2, iR, it);
            objArr[0] = objArrP2;
            for (int i16 = 1; i16 < size; i16++) {
                Object[] objArrR = r();
                h(objArrR, 0, it);
                objArr[i16] = objArrR;
            }
            this.f301911i = F(this.f301911i, O(), objArr);
            Object[] objArrR2 = r();
            h(objArrR2, 0, it);
            this.f301912m = objArrR2;
            this.f301913n = d() + elements.size();
        }
        return true;
    }
}
