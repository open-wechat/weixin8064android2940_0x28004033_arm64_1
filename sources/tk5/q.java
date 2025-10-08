package tk5;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.RandomAccess;

/* loaded from: classes14.dex */
public class q extends AbstractList implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public int f365341d;

    /* renamed from: e, reason: collision with root package name */
    public Object f365342e;

    public static /* synthetic */ void d(int i16) {
        String str = (i16 == 2 || i16 == 3 || i16 == 5 || i16 == 6 || i16 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 2 || i16 == 3 || i16 == 5 || i16 == 6 || i16 == 7) ? 2 : 3];
        switch (i16) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i16 == 2 || i16 == 3) {
            objArr[1] = "iterator";
        } else if (i16 == 5 || i16 == 6 || i16 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i16) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i16 != 2 && i16 != 3 && i16 != 5 && i16 != 6 && i16 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        int i16 = this.f365341d;
        if (i16 == 0) {
            this.f365342e = obj;
        } else if (i16 == 1) {
            this.f365342e = new Object[]{this.f365342e, obj};
        } else {
            Object[] objArr = (Object[]) this.f365342e;
            int length = objArr.length;
            if (i16 >= length) {
                int i17 = ((length * 3) / 2) + 1;
                int i18 = i16 + 1;
                if (i17 < i18) {
                    i17 = i18;
                }
                Object[] objArr2 = new Object[i17];
                this.f365342e = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f365341d] = obj;
        }
        this.f365341d++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f365342e = null;
        this.f365341d = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        int i17;
        if (i16 >= 0 && i16 < (i17 = this.f365341d)) {
            return i17 == 1 ? this.f365342e : ((Object[]) this.f365342e)[i16];
        }
        throw new IndexOutOfBoundsException("Index: " + i16 + ", Size: " + this.f365341d);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        int i16 = this.f365341d;
        if (i16 == 0) {
            return n.f365337d;
        }
        if (i16 == 1) {
            return new o(this);
        }
        Iterator it = super.iterator();
        if (it != null) {
            return it;
        }
        d(3);
        throw null;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i16) {
        int i17;
        Object obj;
        if (i16 < 0 || i16 >= (i17 = this.f365341d)) {
            throw new IndexOutOfBoundsException("Index: " + i16 + ", Size: " + this.f365341d);
        }
        if (i17 == 1) {
            obj = this.f365342e;
            this.f365342e = null;
        } else {
            Object[] objArr = (Object[]) this.f365342e;
            Object obj2 = objArr[i16];
            if (i17 == 2) {
                this.f365342e = objArr[1 - i16];
            } else {
                int i18 = (i17 - i16) - 1;
                if (i18 > 0) {
                    System.arraycopy(objArr, i16 + 1, objArr, i16, i18);
                }
                objArr[this.f365341d - 1] = null;
            }
            obj = obj2;
        }
        this.f365341d--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i16, Object obj) {
        int i17;
        if (i16 < 0 || i16 >= (i17 = this.f365341d)) {
            throw new IndexOutOfBoundsException("Index: " + i16 + ", Size: " + this.f365341d);
        }
        if (i17 == 1) {
            Object obj2 = this.f365342e;
            this.f365342e = obj;
            return obj2;
        }
        Object[] objArr = (Object[]) this.f365342e;
        Object obj3 = objArr[i16];
        objArr[i16] = obj;
        return obj3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f365341d;
    }

    @Override // java.util.List
    public void sort(Comparator comparator) {
        int i16 = this.f365341d;
        if (i16 >= 2) {
            Arrays.sort((Object[]) this.f365342e, 0, i16, comparator);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        if (objArr == null) {
            d(4);
            throw null;
        }
        int length = objArr.length;
        int i16 = this.f365341d;
        if (i16 == 1) {
            if (length == 0) {
                Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), 1);
                objArr2[0] = this.f365342e;
                return objArr2;
            }
            objArr[0] = this.f365342e;
        } else {
            if (length < i16) {
                Object[] objArrCopyOf = Arrays.copyOf((Object[]) this.f365342e, i16, objArr.getClass());
                if (objArrCopyOf != null) {
                    return objArrCopyOf;
                }
                d(6);
                throw null;
            }
            if (i16 != 0) {
                System.arraycopy(this.f365342e, 0, objArr, 0, i16);
            }
        }
        int i17 = this.f365341d;
        if (length > i17) {
            objArr[i17] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        int i17;
        if (i16 >= 0 && i16 <= (i17 = this.f365341d)) {
            if (i17 == 0) {
                this.f365342e = obj;
            } else if (i17 == 1 && i16 == 0) {
                this.f365342e = new Object[]{obj, this.f365342e};
            } else {
                Object[] objArr = new Object[i17 + 1];
                if (i17 == 1) {
                    objArr[0] = this.f365342e;
                } else {
                    Object[] objArr2 = (Object[]) this.f365342e;
                    System.arraycopy(objArr2, 0, objArr, 0, i16);
                    System.arraycopy(objArr2, i16, objArr, i16 + 1, this.f365341d - i16);
                }
                objArr[i16] = obj;
                this.f365342e = objArr;
            }
            this.f365341d++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("Index: " + i16 + ", Size: " + this.f365341d);
    }
}
