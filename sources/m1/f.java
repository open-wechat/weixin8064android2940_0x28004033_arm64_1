package m1;

import java.util.Arrays;
import java.util.ListIterator;
import kotlin.jvm.internal.o;
import ph5.v;

/* loaded from: classes12.dex */
public final class f extends c {

    /* renamed from: e, reason: collision with root package name */
    public final Object[] f301901e;

    /* renamed from: f, reason: collision with root package name */
    public final Object[] f301902f;

    /* renamed from: g, reason: collision with root package name */
    public final int f301903g;

    /* renamed from: h, reason: collision with root package name */
    public final int f301904h;

    public f(Object[] root, Object[] tail, int i16, int i17) {
        o.g(root, "root");
        o.g(tail, "tail");
        this.f301901e = root;
        this.f301902f = tail;
        this.f301903g = i16;
        this.f301904h = i17;
        if (d() > 32) {
            return;
        }
        throw new IllegalArgumentException(("Trie-based persistent vector should have at least 33 elements, got " + d()).toString());
    }

    @Override // java.util.List, l1.e
    public l1.e add(int i16, Object obj) {
        p1.c.b(i16, d());
        if (i16 == d()) {
            return add(obj);
        }
        int iN = n();
        if (i16 >= iN) {
            return g(this.f301901e, i16 - iN, obj);
        }
        e eVar = new e(null);
        return g(e(this.f301901e, this.f301904h, i16, obj, eVar), 0, eVar.f301900a);
    }

    @Override // ph5.b
    public int d() {
        return this.f301903g;
    }

    public final Object[] e(Object[] objArr, int i16, int i17, Object obj, e eVar) {
        Object[] objArr2;
        int i18 = (i17 >> i16) & 31;
        if (i16 == 0) {
            if (i18 == 0) {
                objArr2 = new Object[32];
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
                o.f(objArrCopyOf, "copyOf(this, newSize)");
                objArr2 = objArrCopyOf;
            }
            v.k(objArr, objArr2, i18 + 1, i18, 31);
            eVar.f301900a = objArr[31];
            objArr2[i18] = obj;
            return objArr2;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        o.f(objArrCopyOf2, "copyOf(this, newSize)");
        int i19 = i16 - 5;
        Object obj2 = objArr[i18];
        if (obj2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        }
        objArrCopyOf2[i18] = e((Object[]) obj2, i19, i17, obj, eVar);
        while (true) {
            i18++;
            if (i18 >= 32 || objArrCopyOf2[i18] == null) {
                break;
            }
            Object obj3 = objArr[i18];
            if (obj3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            }
            objArrCopyOf2[i18] = e((Object[]) obj3, i19, 0, eVar.f301900a, eVar);
        }
        return objArrCopyOf2;
    }

    public final f g(Object[] objArr, int i16, Object obj) {
        int iN = n();
        int i17 = this.f301903g;
        int i18 = i17 - iN;
        Object[] objArr2 = this.f301902f;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        o.f(objArrCopyOf, "copyOf(this, newSize)");
        if (i18 < 32) {
            v.k(objArr2, objArrCopyOf, i16 + 1, i16, i18);
            objArrCopyOf[i16] = obj;
            return new f(objArr, objArrCopyOf, i17 + 1, this.f301904h);
        }
        Object obj2 = objArr2[31];
        v.k(objArr2, objArrCopyOf, i16 + 1, i16, i18 - 1);
        objArrCopyOf[i16] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return j(objArr, objArrCopyOf, objArr3);
    }

    @Override // java.util.List
    public Object get(int i16) {
        Object[] objArr;
        p1.c.a(i16, d());
        if (n() <= i16) {
            objArr = this.f301902f;
        } else {
            objArr = this.f301901e;
            for (int i17 = this.f301904h; i17 > 0; i17 -= 5) {
                Object obj = objArr[(i16 >> i17) & 31];
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                }
                objArr = (Object[]) obj;
            }
        }
        return objArr[i16 & 31];
    }

    public final Object[] h(Object[] objArr, int i16, int i17, e eVar) {
        Object[] objArrH;
        int i18 = (i17 >> i16) & 31;
        if (i16 == 5) {
            eVar.f301900a = objArr[i18];
            objArrH = null;
        } else {
            Object obj = objArr[i18];
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            }
            objArrH = h((Object[]) obj, i16 - 5, i17, eVar);
        }
        if (objArrH == null && i18 == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        o.f(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i18] = objArrH;
        return objArrCopyOf;
    }

    public final f j(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i16 = this.f301903g;
        int i17 = i16 >> 5;
        int i18 = this.f301904h;
        if (i17 <= (1 << i18)) {
            return new f(k(objArr, i18, objArr2), objArr3, i16 + 1, i18);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i19 = i18 + 5;
        return new f(k(objArr4, i19, objArr2), objArr3, i16 + 1, i19);
    }

    public final Object[] k(Object[] objArr, int i16, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iD = ((d() - 1) >> i16) & 31;
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            o.f(objArrCopyOf, "copyOf(this, newSize)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i16 == 5) {
            objArrCopyOf[iD] = objArr2;
        } else {
            objArrCopyOf[iD] = k((Object[]) objArrCopyOf[iD], i16 - 5, objArr2);
        }
        return objArrCopyOf;
    }

    public final Object[] l(Object[] objArr, int i16, int i17, e eVar) {
        Object[] objArrCopyOf;
        int i18 = (i17 >> i16) & 31;
        if (i16 == 0) {
            if (i18 == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                o.f(objArrCopyOf, "copyOf(this, newSize)");
            }
            v.k(objArr, objArrCopyOf, i18, i18 + 1, 32);
            objArrCopyOf[31] = eVar.f301900a;
            eVar.f301900a = objArr[i18];
            return objArrCopyOf;
        }
        int iN = objArr[31] == null ? 31 & ((n() - 1) >> i16) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        o.f(objArrCopyOf2, "copyOf(this, newSize)");
        int i19 = i16 - 5;
        int i26 = i18 + 1;
        if (i26 <= iN) {
            while (true) {
                Object obj = objArrCopyOf2[iN];
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                }
                objArrCopyOf2[iN] = l((Object[]) obj, i19, 0, eVar);
                if (iN == i26) {
                    break;
                }
                iN--;
            }
        }
        Object obj2 = objArrCopyOf2[i18];
        if (obj2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        }
        objArrCopyOf2[i18] = l((Object[]) obj2, i19, i17, eVar);
        return objArrCopyOf2;
    }

    @Override // ph5.h, java.util.List
    public ListIterator listIterator(int i16) {
        p1.c.b(i16, d());
        return new i(this.f301901e, this.f301902f, i16, d(), (this.f301904h / 5) + 1);
    }

    public final l1.e m(Object[] objArr, int i16, int i17, int i18) {
        f fVar;
        int iD = d() - i16;
        if (iD != 1) {
            Object[] objArr2 = this.f301902f;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            o.f(objArrCopyOf, "copyOf(this, newSize)");
            int i19 = iD - 1;
            if (i18 < i19) {
                v.k(objArr2, objArrCopyOf, i18, i18 + 1, iD);
            }
            objArrCopyOf[i19] = null;
            return new f(objArr, objArrCopyOf, (i16 + iD) - 1, i17);
        }
        if (i17 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                o.f(objArr, "copyOf(this, newSize)");
            }
            return new l(objArr);
        }
        e eVar = new e(null);
        Object[] objArrH = h(objArr, i17, i16 - 1, eVar);
        o.d(objArrH);
        Object obj = eVar.f301900a;
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        }
        Object[] objArr3 = (Object[]) obj;
        if (objArrH[1] == null) {
            Object obj2 = objArrH[0];
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            }
            fVar = new f((Object[]) obj2, objArr3, i16, i17 - 5);
        } else {
            fVar = new f(objArrH, objArr3, i16, i17);
        }
        return fVar;
    }

    public final int n() {
        return (d() - 1) & (-32);
    }

    public final Object[] o(Object[] objArr, int i16, int i17, Object obj) {
        int i18 = (i17 >> i16) & 31;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        o.f(objArrCopyOf, "copyOf(this, newSize)");
        if (i16 == 0) {
            objArrCopyOf[i18] = obj;
        } else {
            Object obj2 = objArrCopyOf[i18];
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            }
            objArrCopyOf[i18] = o((Object[]) obj2, i16 - 5, i17, obj);
        }
        return objArrCopyOf;
    }

    @Override // ph5.h, java.util.List, l1.e
    public l1.e set(int i16, Object obj) {
        p1.c.a(i16, d());
        int iN = n();
        Object[] objArr = this.f301902f;
        Object[] objArr2 = this.f301901e;
        int i17 = this.f301904h;
        if (iN > i16) {
            return new f(o(objArr2, i17, i16, obj), objArr, d(), i17);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        o.f(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i16 & 31] = obj;
        return new f(objArr2, objArrCopyOf, d(), i17);
    }

    @Override // l1.e
    public l1.e u(di5.l predicate) {
        o.g(predicate, "predicate");
        h hVar = new h(this, this.f301901e, this.f301902f, this.f301904h);
        hVar.L(predicate);
        return hVar.g();
    }

    @Override // l1.e
    public l1.e y(int i16) {
        p1.c.a(i16, d());
        int iN = n();
        Object[] objArr = this.f301901e;
        int i17 = this.f301904h;
        return i16 >= iN ? m(objArr, iN, i17, i16 - iN) : m(l(objArr, i17, i16, new e(this.f301902f[0])), iN, i17, 0);
    }

    @Override // l1.e
    public l1.d z() {
        return new h(this, this.f301901e, this.f301902f, this.f301904h);
    }

    @Override // java.util.Collection, java.util.List, l1.e
    public l1.e add(Object obj) {
        int iN = n();
        int i16 = this.f301903g;
        int i17 = i16 - iN;
        Object[] objArr = this.f301902f;
        Object[] objArr2 = this.f301901e;
        if (i17 < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
            o.f(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i17] = obj;
            return new f(objArr2, objArrCopyOf, i16 + 1, this.f301904h);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return j(objArr2, objArr, objArr3);
    }
}
