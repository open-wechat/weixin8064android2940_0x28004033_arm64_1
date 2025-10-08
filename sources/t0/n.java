package t0;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* loaded from: classes12.dex */
public class n {

    /* renamed from: g, reason: collision with root package name */
    public static Object[] f360068g;

    /* renamed from: h, reason: collision with root package name */
    public static int f360069h;

    /* renamed from: i, reason: collision with root package name */
    public static Object[] f360070i;

    /* renamed from: m, reason: collision with root package name */
    public static int f360071m;

    /* renamed from: d, reason: collision with root package name */
    public int[] f360072d;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f360073e;

    /* renamed from: f, reason: collision with root package name */
    public int f360074f;

    public n() {
        this.f360072d = e.f360046a;
        this.f360073e = e.f360047b;
        this.f360074f = 0;
    }

    private void a(int i16) {
        if (i16 == 8) {
            synchronized (n.class) {
                Object[] objArr = f360070i;
                if (objArr != null) {
                    this.f360073e = objArr;
                    f360070i = (Object[]) objArr[0];
                    this.f360072d = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f360071m--;
                    return;
                }
            }
        } else if (i16 == 4) {
            synchronized (n.class) {
                Object[] objArr2 = f360068g;
                if (objArr2 != null) {
                    this.f360073e = objArr2;
                    f360068g = (Object[]) objArr2[0];
                    this.f360072d = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f360069h--;
                    return;
                }
            }
        }
        this.f360072d = new int[i16];
        this.f360073e = new Object[i16 << 1];
    }

    public static void c(int[] iArr, Object[] objArr, int i16) {
        if (iArr.length == 8) {
            synchronized (n.class) {
                if (f360071m < 10) {
                    objArr[0] = f360070i;
                    objArr[1] = iArr;
                    for (int i17 = (i16 << 1) - 1; i17 >= 2; i17--) {
                        objArr[i17] = null;
                    }
                    f360070i = objArr;
                    f360071m++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (n.class) {
                if (f360069h < 10) {
                    objArr[0] = f360068g;
                    objArr[1] = iArr;
                    for (int i18 = (i16 << 1) - 1; i18 >= 2; i18--) {
                        objArr[i18] = null;
                    }
                    f360068g = objArr;
                    f360069h++;
                }
            }
        }
    }

    public void b(int i16) {
        int i17 = this.f360074f;
        int[] iArr = this.f360072d;
        if (iArr.length < i16) {
            Object[] objArr = this.f360073e;
            a(i16);
            if (this.f360074f > 0) {
                System.arraycopy(iArr, 0, this.f360072d, 0, i17);
                System.arraycopy(objArr, 0, this.f360073e, 0, i17 << 1);
            }
            c(iArr, objArr, i17);
        }
        if (this.f360074f != i17) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i16 = this.f360074f;
        if (i16 > 0) {
            int[] iArr = this.f360072d;
            Object[] objArr = this.f360073e;
            this.f360072d = e.f360046a;
            this.f360073e = e.f360047b;
            this.f360074f = 0;
            c(iArr, objArr, i16);
        }
        if (this.f360074f > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return e(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return g(obj) >= 0;
    }

    int d(Object obj, int i16) {
        int i17 = this.f360074f;
        if (i17 == 0) {
            return -1;
        }
        try {
            int iA = e.a(this.f360072d, i17, i16);
            if (iA < 0 || obj.equals(this.f360073e[iA << 1])) {
                return iA;
            }
            int i18 = iA + 1;
            while (i18 < i17 && this.f360072d[i18] == i16) {
                if (obj.equals(this.f360073e[i18 << 1])) {
                    return i18;
                }
                i18++;
            }
            for (int i19 = iA - 1; i19 >= 0 && this.f360072d[i19] == i16; i19--) {
                if (obj.equals(this.f360073e[i19 << 1])) {
                    return i19;
                }
            }
            return ~i18;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public int e(Object obj) {
        return obj == null ? f() : d(obj, obj.hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f360074f != nVar.f360074f) {
                return false;
            }
            for (int i16 = 0; i16 < this.f360074f; i16++) {
                try {
                    Object objH = h(i16);
                    Object objJ = j(i16);
                    Object orDefault = nVar.getOrDefault(objH, null);
                    if (objJ == null) {
                        if (orDefault != null || !nVar.containsKey(objH)) {
                            return false;
                        }
                    } else if (!objJ.equals(orDefault)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f360074f != map.size()) {
                return false;
            }
            for (int i17 = 0; i17 < this.f360074f; i17++) {
                try {
                    Object objH2 = h(i17);
                    Object objJ2 = j(i17);
                    Object obj2 = map.get(objH2);
                    if (objJ2 == null) {
                        if (obj2 != null || !map.containsKey(objH2)) {
                            return false;
                        }
                    } else if (!objJ2.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public int f() {
        int i16 = this.f360074f;
        if (i16 == 0) {
            return -1;
        }
        try {
            int iA = e.a(this.f360072d, i16, 0);
            if (iA < 0 || this.f360073e[iA << 1] == null) {
                return iA;
            }
            int i17 = iA + 1;
            while (i17 < i16 && this.f360072d[i17] == 0) {
                if (this.f360073e[i17 << 1] == null) {
                    return i17;
                }
                i17++;
            }
            for (int i18 = iA - 1; i18 >= 0 && this.f360072d[i18] == 0; i18--) {
                if (this.f360073e[i18 << 1] == null) {
                    return i18;
                }
            }
            return ~i17;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    int g(Object obj) {
        int i16 = this.f360074f * 2;
        Object[] objArr = this.f360073e;
        if (obj == null) {
            for (int i17 = 1; i17 < i16; i17 += 2) {
                if (objArr[i17] == null) {
                    return i17 >> 1;
                }
            }
            return -1;
        }
        for (int i18 = 1; i18 < i16; i18 += 2) {
            if (obj.equals(objArr[i18])) {
                return i18 >> 1;
            }
        }
        return -1;
    }

    public Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int iE = e(obj);
        return iE >= 0 ? this.f360073e[(iE << 1) + 1] : obj2;
    }

    public Object h(int i16) {
        return this.f360073e[i16 << 1];
    }

    public int hashCode() {
        int[] iArr = this.f360072d;
        Object[] objArr = this.f360073e;
        int i16 = this.f360074f;
        int i17 = 1;
        int i18 = 0;
        int iHashCode = 0;
        while (i18 < i16) {
            Object obj = objArr[i17];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i18];
            i18++;
            i17 += 2;
        }
        return iHashCode;
    }

    public Object i(int i16) {
        Object[] objArr = this.f360073e;
        int i17 = i16 << 1;
        Object obj = objArr[i17 + 1];
        int i18 = this.f360074f;
        int i19 = 0;
        if (i18 <= 1) {
            c(this.f360072d, objArr, i18);
            this.f360072d = e.f360046a;
            this.f360073e = e.f360047b;
        } else {
            int i26 = i18 - 1;
            int[] iArr = this.f360072d;
            if (iArr.length <= 8 || i18 >= iArr.length / 3) {
                if (i16 < i26) {
                    int i27 = i16 + 1;
                    int i28 = i26 - i16;
                    System.arraycopy(iArr, i27, iArr, i16, i28);
                    Object[] objArr2 = this.f360073e;
                    System.arraycopy(objArr2, i27 << 1, objArr2, i17, i28 << 1);
                }
                Object[] objArr3 = this.f360073e;
                int i29 = i26 << 1;
                objArr3[i29] = null;
                objArr3[i29 + 1] = null;
            } else {
                a(i18 > 8 ? i18 + (i18 >> 1) : 8);
                if (i18 != this.f360074f) {
                    throw new ConcurrentModificationException();
                }
                if (i16 > 0) {
                    System.arraycopy(iArr, 0, this.f360072d, 0, i16);
                    System.arraycopy(objArr, 0, this.f360073e, 0, i17);
                }
                if (i16 < i26) {
                    int i36 = i16 + 1;
                    int i37 = i26 - i16;
                    System.arraycopy(iArr, i36, this.f360072d, i16, i37);
                    System.arraycopy(objArr, i36 << 1, this.f360073e, i17, i37 << 1);
                }
            }
            i19 = i26;
        }
        if (i18 != this.f360074f) {
            throw new ConcurrentModificationException();
        }
        this.f360074f = i19;
        return obj;
    }

    public boolean isEmpty() {
        return this.f360074f <= 0;
    }

    public Object j(int i16) {
        return this.f360073e[(i16 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i16;
        int iD;
        int i17 = this.f360074f;
        if (obj == null) {
            iD = f();
            i16 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i16 = iHashCode;
            iD = d(obj, iHashCode);
        }
        if (iD >= 0) {
            int i18 = (iD << 1) + 1;
            Object[] objArr = this.f360073e;
            Object obj3 = objArr[i18];
            objArr[i18] = obj2;
            return obj3;
        }
        int i19 = ~iD;
        int[] iArr = this.f360072d;
        if (i17 >= iArr.length) {
            int i26 = 8;
            if (i17 >= 8) {
                i26 = (i17 >> 1) + i17;
            } else if (i17 < 4) {
                i26 = 4;
            }
            Object[] objArr2 = this.f360073e;
            a(i26);
            if (i17 != this.f360074f) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f360072d;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f360073e, 0, objArr2.length);
            }
            c(iArr, objArr2, i17);
        }
        if (i19 < i17) {
            int[] iArr3 = this.f360072d;
            int i27 = i19 + 1;
            System.arraycopy(iArr3, i19, iArr3, i27, i17 - i19);
            Object[] objArr3 = this.f360073e;
            System.arraycopy(objArr3, i19 << 1, objArr3, i27 << 1, (this.f360074f - i19) << 1);
        }
        int i28 = this.f360074f;
        if (i17 == i28) {
            int[] iArr4 = this.f360072d;
            if (i19 < iArr4.length) {
                iArr4[i19] = i16;
                Object[] objArr4 = this.f360073e;
                int i29 = i19 << 1;
                objArr4[i29] = obj;
                objArr4[i29 + 1] = obj2;
                this.f360074f = i28 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object orDefault = getOrDefault(obj, null);
        return orDefault == null ? put(obj, obj2) : orDefault;
    }

    public Object remove(Object obj) {
        int iE = e(obj);
        if (iE >= 0) {
            return i(iE);
        }
        return null;
    }

    public Object replace(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0) {
            return null;
        }
        int i16 = (iE << 1) + 1;
        Object[] objArr = this.f360073e;
        Object obj3 = objArr[i16];
        objArr[i16] = obj2;
        return obj3;
    }

    public int size() {
        return this.f360074f;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb6 = new StringBuilder(this.f360074f * 28);
        sb6.append('{');
        for (int i16 = 0; i16 < this.f360074f; i16++) {
            if (i16 > 0) {
                sb6.append(", ");
            }
            Object objH = h(i16);
            if (objH != this) {
                sb6.append(objH);
            } else {
                sb6.append("(this Map)");
            }
            sb6.append('=');
            Object objJ = j(i16);
            if (objJ != this) {
                sb6.append(objJ);
            } else {
                sb6.append("(this Map)");
            }
        }
        sb6.append('}');
        return sb6.toString();
    }

    public boolean remove(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        Object objJ = j(iE);
        if (obj2 != objJ && (obj2 == null || !obj2.equals(objJ))) {
            return false;
        }
        i(iE);
        return true;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int iE = e(obj);
        if (iE < 0) {
            return false;
        }
        Object objJ = j(iE);
        if (objJ != obj2 && (obj2 == null || !obj2.equals(objJ))) {
            return false;
        }
        int i16 = (iE << 1) + 1;
        Object[] objArr = this.f360073e;
        Object obj4 = objArr[i16];
        objArr[i16] = obj3;
        return true;
    }

    public n(int i16) {
        if (i16 == 0) {
            this.f360072d = e.f360046a;
            this.f360073e = e.f360047b;
        } else {
            a(i16);
        }
        this.f360074f = 0;
    }
}
