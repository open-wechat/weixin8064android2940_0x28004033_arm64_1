package t0;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes12.dex */
public final class d implements Collection, Set {

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f360036h = new int[0];

    /* renamed from: i, reason: collision with root package name */
    public static final Object[] f360037i = new Object[0];

    /* renamed from: m, reason: collision with root package name */
    public static Object[] f360038m;

    /* renamed from: n, reason: collision with root package name */
    public static int f360039n;

    /* renamed from: o, reason: collision with root package name */
    public static Object[] f360040o;

    /* renamed from: p, reason: collision with root package name */
    public static int f360041p;

    /* renamed from: d, reason: collision with root package name */
    public int[] f360042d;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f360043e;

    /* renamed from: f, reason: collision with root package name */
    public int f360044f;

    /* renamed from: g, reason: collision with root package name */
    public m f360045g;

    public d(Collection collection) {
        this(0);
        if (collection != null) {
            addAll(collection);
        }
    }

    public static void e(int[] iArr, Object[] objArr, int i16) {
        if (iArr.length == 8) {
            synchronized (d.class) {
                if (f360041p < 10) {
                    objArr[0] = f360040o;
                    objArr[1] = iArr;
                    for (int i17 = i16 - 1; i17 >= 2; i17--) {
                        objArr[i17] = null;
                    }
                    f360040o = objArr;
                    f360041p++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (d.class) {
                if (f360039n < 10) {
                    objArr[0] = f360038m;
                    objArr[1] = iArr;
                    for (int i18 = i16 - 1; i18 >= 2; i18--) {
                        objArr[i18] = null;
                    }
                    f360038m = objArr;
                    f360039n++;
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i16;
        int iG;
        if (obj == null) {
            iG = h();
            i16 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i16 = iHashCode;
            iG = g(obj, iHashCode);
        }
        if (iG >= 0) {
            return false;
        }
        int i17 = ~iG;
        int i18 = this.f360044f;
        int[] iArr = this.f360042d;
        if (i18 >= iArr.length) {
            int i19 = 8;
            if (i18 >= 8) {
                i19 = (i18 >> 1) + i18;
            } else if (i18 < 4) {
                i19 = 4;
            }
            Object[] objArr = this.f360043e;
            d(i19);
            int[] iArr2 = this.f360042d;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f360043e, 0, objArr.length);
            }
            e(iArr, objArr, this.f360044f);
        }
        int i26 = this.f360044f;
        if (i17 < i26) {
            int[] iArr3 = this.f360042d;
            int i27 = i17 + 1;
            System.arraycopy(iArr3, i17, iArr3, i27, i26 - i17);
            Object[] objArr2 = this.f360043e;
            System.arraycopy(objArr2, i17, objArr2, i27, this.f360044f - i17);
        }
        this.f360042d[i17] = i16;
        this.f360043e[i17] = obj;
        this.f360044f++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        int size = this.f360044f + collection.size();
        int[] iArr = this.f360042d;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f360043e;
            d(size);
            int i16 = this.f360044f;
            if (i16 > 0) {
                System.arraycopy(iArr, 0, this.f360042d, 0, i16);
                System.arraycopy(objArr, 0, this.f360043e, 0, this.f360044f);
            }
            e(iArr, objArr, this.f360044f);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i16 = this.f360044f;
        if (i16 != 0) {
            e(this.f360042d, this.f360043e, i16);
            this.f360042d = f360036h;
            this.f360043e = f360037i;
            this.f360044f = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void d(int i16) {
        if (i16 == 8) {
            synchronized (d.class) {
                Object[] objArr = f360040o;
                if (objArr != null) {
                    this.f360043e = objArr;
                    f360040o = (Object[]) objArr[0];
                    this.f360042d = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f360041p--;
                    return;
                }
            }
        } else if (i16 == 4) {
            synchronized (d.class) {
                Object[] objArr2 = f360038m;
                if (objArr2 != null) {
                    this.f360043e = objArr2;
                    f360038m = (Object[]) objArr2[0];
                    this.f360042d = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f360039n--;
                    return;
                }
            }
        }
        this.f360042d = new int[i16];
        this.f360043e = new Object[i16];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f360044f != set.size()) {
                return false;
            }
            for (int i16 = 0; i16 < this.f360044f; i16++) {
                try {
                    if (!set.contains(this.f360043e[i16])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public final int g(Object obj, int i16) {
        int i17 = this.f360044f;
        if (i17 == 0) {
            return -1;
        }
        int iA = e.a(this.f360042d, i17, i16);
        if (iA < 0 || obj.equals(this.f360043e[iA])) {
            return iA;
        }
        int i18 = iA + 1;
        while (i18 < i17 && this.f360042d[i18] == i16) {
            if (obj.equals(this.f360043e[i18])) {
                return i18;
            }
            i18++;
        }
        for (int i19 = iA - 1; i19 >= 0 && this.f360042d[i19] == i16; i19--) {
            if (obj.equals(this.f360043e[i19])) {
                return i19;
            }
        }
        return ~i18;
    }

    public final int h() {
        int i16 = this.f360044f;
        if (i16 == 0) {
            return -1;
        }
        int iA = e.a(this.f360042d, i16, 0);
        if (iA < 0 || this.f360043e[iA] == null) {
            return iA;
        }
        int i17 = iA + 1;
        while (i17 < i16 && this.f360042d[i17] == 0) {
            if (this.f360043e[i17] == null) {
                return i17;
            }
            i17++;
        }
        for (int i18 = iA - 1; i18 >= 0 && this.f360042d[i18] == 0; i18--) {
            if (this.f360043e[i18] == null) {
                return i18;
            }
        }
        return ~i17;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f360042d;
        int i16 = this.f360044f;
        int i17 = 0;
        for (int i18 = 0; i18 < i16; i18++) {
            i17 += iArr[i18];
        }
        return i17;
    }

    public int indexOf(Object obj) {
        return obj == null ? h() : g(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f360044f <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        if (this.f360045g == null) {
            this.f360045g = new c(this);
        }
        m mVar = this.f360045g;
        if (mVar.f360066b == null) {
            mVar.f360066b = new j(mVar);
        }
        return mVar.f360066b.iterator();
    }

    public Object j(int i16) {
        Object[] objArr = this.f360043e;
        Object obj = objArr[i16];
        int i17 = this.f360044f;
        if (i17 <= 1) {
            e(this.f360042d, objArr, i17);
            this.f360042d = f360036h;
            this.f360043e = f360037i;
            this.f360044f = 0;
        } else {
            int[] iArr = this.f360042d;
            if (iArr.length <= 8 || i17 >= iArr.length / 3) {
                int i18 = i17 - 1;
                this.f360044f = i18;
                if (i16 < i18) {
                    int i19 = i16 + 1;
                    System.arraycopy(iArr, i19, iArr, i16, i18 - i16);
                    Object[] objArr2 = this.f360043e;
                    System.arraycopy(objArr2, i19, objArr2, i16, this.f360044f - i16);
                }
                this.f360043e[this.f360044f] = null;
            } else {
                d(i17 > 8 ? i17 + (i17 >> 1) : 8);
                this.f360044f--;
                if (i16 > 0) {
                    System.arraycopy(iArr, 0, this.f360042d, 0, i16);
                    System.arraycopy(objArr, 0, this.f360043e, 0, i16);
                }
                int i26 = this.f360044f;
                if (i16 < i26) {
                    int i27 = i16 + 1;
                    System.arraycopy(iArr, i27, this.f360042d, i16, i26 - i16);
                    System.arraycopy(objArr, i27, this.f360043e, i16, this.f360044f - i16);
                }
            }
        }
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        j(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        boolean z16 = false;
        for (int i16 = this.f360044f - 1; i16 >= 0; i16--) {
            if (!collection.contains(this.f360043e[i16])) {
                j(i16);
                z16 = true;
            }
        }
        return z16;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f360044f;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i16 = this.f360044f;
        Object[] objArr = new Object[i16];
        System.arraycopy(this.f360043e, 0, objArr, 0, i16);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb6 = new StringBuilder(this.f360044f * 14);
        sb6.append('{');
        for (int i16 = 0; i16 < this.f360044f; i16++) {
            if (i16 > 0) {
                sb6.append(", ");
            }
            Object obj = this.f360043e[i16];
            if (obj != this) {
                sb6.append(obj);
            } else {
                sb6.append("(this Set)");
            }
        }
        sb6.append('}');
        return sb6.toString();
    }

    public d(int i16) {
        if (i16 == 0) {
            this.f360042d = f360036h;
            this.f360043e = f360037i;
        } else {
            d(i16);
        }
        this.f360044f = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f360044f) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f360044f);
        }
        System.arraycopy(this.f360043e, 0, objArr, 0, this.f360044f);
        int length = objArr.length;
        int i16 = this.f360044f;
        if (length > i16) {
            objArr[i16] = null;
        }
        return objArr;
    }
}
