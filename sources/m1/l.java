package m1;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.o;
import ph5.v;
import ph5.z;

/* loaded from: classes12.dex */
public final class l extends c implements l1.b {

    /* renamed from: f */
    public static final l f301921f = new l(new Object[0]);

    /* renamed from: e */
    public final Object[] f301922e;

    public l(Object[] buffer) {
        o.g(buffer, "buffer");
        this.f301922e = buffer;
    }

    @Override // java.util.List, l1.e
    public l1.e add(int i16, Object obj) {
        Object[] objArr = this.f301922e;
        p1.c.b(i16, objArr.length);
        Object[] objArr2 = this.f301922e;
        if (i16 == objArr2.length) {
            return add(obj);
        }
        if (objArr2.length < 32) {
            Object[] objArr3 = new Object[objArr2.length + 1];
            v.o(objArr2, objArr3, 0, 0, i16, 6, null);
            v.k(objArr2, objArr3, i16 + 1, i16, objArr.length);
            objArr3[i16] = obj;
            return new l(objArr3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        o.f(objArrCopyOf, "copyOf(this, size)");
        v.k(objArr2, objArrCopyOf, i16 + 1, i16, objArr.length - 1);
        objArrCopyOf[i16] = obj;
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr2[31];
        return new f(objArrCopyOf, objArr4, objArr.length + 1, 0);
    }

    @Override // m1.c, java.util.Collection, java.util.List, l1.e
    public l1.e addAll(Collection elements) {
        o.g(elements, "elements");
        if (d() + elements.size() > 32) {
            l1.d dVarZ = z();
            dVarZ.addAll(elements);
            return ((h) dVarZ).g();
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f301922e, d() + elements.size());
        o.f(objArrCopyOf, "copyOf(this, newSize)");
        int iD = d();
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            objArrCopyOf[iD] = it.next();
            iD++;
        }
        return new l(objArrCopyOf);
    }

    @Override // ph5.b
    public int d() {
        return this.f301922e.length;
    }

    @Override // java.util.List
    public Object get(int i16) {
        p1.c.a(i16, d());
        return this.f301922e[i16];
    }

    @Override // ph5.h, java.util.List
    public int indexOf(Object obj) {
        return z.S(this.f301922e, obj);
    }

    @Override // ph5.h, java.util.List
    public int lastIndexOf(Object obj) {
        Object[] objArr = this.f301922e;
        o.g(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i16 = length - 1;
                if (objArr[length] == null) {
                    return length;
                }
                if (i16 < 0) {
                    return -1;
                }
                length = i16;
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 < 0) {
                return -1;
            }
            while (true) {
                int i17 = length2 - 1;
                if (o.b(obj, objArr[length2])) {
                    return length2;
                }
                if (i17 < 0) {
                    return -1;
                }
                length2 = i17;
            }
        }
    }

    @Override // ph5.h, java.util.List
    public ListIterator listIterator(int i16) {
        p1.c.b(i16, d());
        return new d(this.f301922e, i16, d());
    }

    @Override // ph5.h, java.util.List, l1.e
    public l1.e set(int i16, Object obj) {
        p1.c.a(i16, d());
        Object[] objArr = this.f301922e;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        o.f(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i16] = obj;
        return new l(objArrCopyOf);
    }

    @Override // l1.e
    public l1.e u(di5.l predicate) {
        o.g(predicate, "predicate");
        int iD = d();
        int iD2 = d();
        Object[] objArr = this.f301922e;
        boolean z16 = false;
        Object[] objArrCopyOf = objArr;
        for (int i16 = 0; i16 < iD2; i16++) {
            Object obj = objArr[i16];
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                if (!z16) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    o.f(objArrCopyOf, "copyOf(this, size)");
                    z16 = true;
                    iD = i16;
                }
            } else if (z16) {
                objArrCopyOf[iD] = obj;
                iD++;
            }
        }
        return iD == d() ? this : iD == 0 ? f301921f : new l(v.r(objArrCopyOf, 0, iD));
    }

    @Override // l1.e
    public l1.e y(int i16) {
        p1.c.a(i16, d());
        if (d() == 1) {
            return f301921f;
        }
        int iD = d() - 1;
        Object[] objArr = this.f301922e;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, iD);
        o.f(objArrCopyOf, "copyOf(this, newSize)");
        v.k(objArr, objArrCopyOf, i16, i16 + 1, d());
        return new l(objArrCopyOf);
    }

    @Override // l1.e
    public l1.d z() {
        return new h(this, null, this.f301922e, 0);
    }

    @Override // java.util.Collection, java.util.List, l1.e
    public l1.e add(Object obj) {
        Object[] objArr = this.f301922e;
        if (objArr.length < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
            o.f(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[objArr.length] = obj;
            return new l(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new f(objArr, objArr2, objArr.length + 1, 0);
    }
}
