package k1;

import java.util.Arrays;
import kotlin.jvm.internal.o;
import ph5.v;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public int[] f285530a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f285531b;

    /* renamed from: c, reason: collision with root package name */
    public d[] f285532c;

    /* renamed from: d, reason: collision with root package name */
    public int f285533d;

    public e() {
        int[] iArr = new int[50];
        for (int i16 = 0; i16 < 50; i16++) {
            iArr[i16] = i16;
        }
        this.f285530a = iArr;
        this.f285531b = new Object[50];
        this.f285532c = new d[50];
    }

    public final boolean a(Object value, Object scope) {
        int iB;
        d dVarD;
        o.g(value, "value");
        o.g(scope, "scope");
        if (this.f285533d > 0) {
            iB = b(value);
            if (iB >= 0) {
                dVarD = d(iB);
            }
            return dVarD.add(scope);
        }
        iB = -1;
        int i16 = -(iB + 1);
        int i17 = this.f285533d;
        int[] iArr = this.f285530a;
        if (i17 < iArr.length) {
            int i18 = iArr[i17];
            this.f285531b[i18] = value;
            d[] dVarArr = this.f285532c;
            d dVar = dVarArr[i18];
            if (dVar == null) {
                dVar = new d();
                dVarArr[i18] = dVar;
            }
            dVarD = dVar;
            if (i16 < i17) {
                v.j(iArr, iArr, i16 + 1, i16, i17);
            }
            this.f285530a[i16] = i18;
            this.f285533d++;
        } else {
            int length = iArr.length * 2;
            Object[] objArrCopyOf = Arrays.copyOf(this.f285532c, length);
            o.f(objArrCopyOf, "copyOf(this, newSize)");
            d[] dVarArr2 = (d[]) objArrCopyOf;
            this.f285532c = dVarArr2;
            d dVar2 = new d();
            dVarArr2[i17] = dVar2;
            Object[] objArrCopyOf2 = Arrays.copyOf(this.f285531b, length);
            o.f(objArrCopyOf2, "copyOf(this, newSize)");
            this.f285531b = objArrCopyOf2;
            objArrCopyOf2[i17] = value;
            int[] iArr2 = new int[length];
            int i19 = this.f285533d;
            while (true) {
                i19++;
                if (i19 >= length) {
                    break;
                }
                iArr2[i19] = i19;
            }
            int i26 = this.f285533d;
            if (i16 < i26) {
                v.j(this.f285530a, iArr2, i16 + 1, i16, i26);
            }
            iArr2[i16] = i17;
            if (i16 > 0) {
                v.m(this.f285530a, iArr2, 0, 0, i16, 6, null);
            }
            this.f285530a = iArr2;
            this.f285533d++;
            dVarD = dVar2;
        }
        return dVarD.add(scope);
    }

    public final int b(Object obj) {
        int iIdentityHashCode = System.identityHashCode(obj);
        int i16 = this.f285533d - 1;
        int i17 = 0;
        while (i17 <= i16) {
            int i18 = (i17 + i16) >>> 1;
            Object obj2 = this.f285531b[this.f285530a[i18]];
            o.d(obj2);
            int iIdentityHashCode2 = System.identityHashCode(obj2);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i17 = i18 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj == obj2) {
                        return i18;
                    }
                    for (int i19 = i18 - 1; -1 < i19; i19--) {
                        Object obj3 = this.f285531b[this.f285530a[i19]];
                        o.d(obj3);
                        if (obj3 == obj) {
                            return i19;
                        }
                        if (System.identityHashCode(obj3) != iIdentityHashCode) {
                            break;
                        }
                    }
                    int i26 = i18 + 1;
                    int i27 = this.f285533d;
                    while (true) {
                        if (i26 >= i27) {
                            i26 = this.f285533d;
                            break;
                        }
                        Object obj4 = this.f285531b[this.f285530a[i26]];
                        o.d(obj4);
                        if (obj4 == obj) {
                            return i26;
                        }
                        if (System.identityHashCode(obj4) != iIdentityHashCode) {
                            break;
                        }
                        i26++;
                    }
                    return -(i26 + 1);
                }
                i16 = i18 - 1;
            }
        }
        return -(i17 + 1);
    }

    public final boolean c(Object value, Object scope) {
        int i16;
        d dVar;
        o.g(value, "value");
        o.g(scope, "scope");
        int iB = b(value);
        if (iB < 0 || (dVar = this.f285532c[(i16 = this.f285530a[iB])]) == null) {
            return false;
        }
        boolean zRemove = dVar.remove(scope);
        if (dVar.f285528d == 0) {
            int i17 = iB + 1;
            int i18 = this.f285533d;
            if (i17 < i18) {
                int[] iArr = this.f285530a;
                v.j(iArr, iArr, iB, i17, i18);
            }
            int[] iArr2 = this.f285530a;
            int i19 = this.f285533d;
            iArr2[i19 - 1] = i16;
            this.f285531b[i16] = null;
            this.f285533d = i19 - 1;
        }
        return zRemove;
    }

    public final d d(int i16) {
        d dVar = this.f285532c[this.f285530a[i16]];
        o.d(dVar);
        return dVar;
    }
}
