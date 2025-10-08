package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes14.dex */
public final class m6 extends h implements t6, RandomAccess, f9 {

    /* renamed from: g, reason: collision with root package name */
    public static final m6 f26943g;

    /* renamed from: e, reason: collision with root package name */
    public int[] f26944e;

    /* renamed from: f, reason: collision with root package name */
    public int f26945f;

    static {
        m6 m6Var = new m6(new int[0], 0);
        f26943g = m6Var;
        m6Var.f26761d = false;
    }

    public m6() {
        this(new int[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        int i17;
        int iIntValue = ((Integer) obj).intValue();
        d();
        if (i16 < 0 || i16 > (i17 = this.f26945f)) {
            throw new IndexOutOfBoundsException(j(i16));
        }
        int[] iArr = this.f26944e;
        if (i17 < iArr.length) {
            System.arraycopy(iArr, i16, iArr, i16 + 1, i17 - i16);
        } else {
            int[] iArr2 = new int[((i17 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i16);
            System.arraycopy(this.f26944e, i16, iArr2, i16 + 1, this.f26945f - i16);
            this.f26944e = iArr2;
        }
        this.f26944e[i16] = iIntValue;
        this.f26945f++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.h, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        d();
        Charset charset = w6.f27264a;
        collection.getClass();
        if (!(collection instanceof m6)) {
            return super.addAll(collection);
        }
        m6 m6Var = (m6) collection;
        int i16 = m6Var.f26945f;
        if (i16 == 0) {
            return false;
        }
        int i17 = this.f26945f;
        if (Integer.MAX_VALUE - i17 < i16) {
            throw new OutOfMemoryError();
        }
        int i18 = i17 + i16;
        int[] iArr = this.f26944e;
        if (i18 > iArr.length) {
            this.f26944e = Arrays.copyOf(iArr, i18);
        }
        System.arraycopy(m6Var.f26944e, 0, this.f26944e, this.f26945f, m6Var.f26945f);
        this.f26945f = i18;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public void e(int i16) {
        d();
        int i17 = this.f26945f;
        int[] iArr = this.f26944e;
        if (i17 == iArr.length) {
            int[] iArr2 = new int[((i17 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i17);
            this.f26944e = iArr2;
        }
        int[] iArr3 = this.f26944e;
        int i18 = this.f26945f;
        this.f26945f = i18 + 1;
        iArr3[i18] = i16;
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m6)) {
            return super.equals(obj);
        }
        m6 m6Var = (m6) obj;
        if (this.f26945f != m6Var.f26945f) {
            return false;
        }
        int[] iArr = m6Var.f26944e;
        for (int i16 = 0; i16 < this.f26945f; i16++) {
            if (this.f26944e[i16] != iArr[i16]) {
                return false;
            }
        }
        return true;
    }

    public final void g(int i16) {
        if (i16 < 0 || i16 >= this.f26945f) {
            throw new IndexOutOfBoundsException(j(i16));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        return Integer.valueOf(h(i16));
    }

    public int h(int i16) {
        g(i16);
        return this.f26944e[i16];
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i16 = 1;
        for (int i17 = 0; i17 < this.f26945f; i17++) {
            i16 = (i16 * 31) + this.f26944e[i17];
        }
        return i16;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i16 = this.f26945f;
        for (int i17 = 0; i17 < i16; i17++) {
            if (this.f26944e[i17] == iIntValue) {
                return i17;
            }
        }
        return -1;
    }

    public final String j(int i16) {
        int i17 = this.f26945f;
        StringBuilder sb6 = new StringBuilder(35);
        sb6.append("Index:");
        sb6.append(i16);
        sb6.append(", Size:");
        sb6.append(i17);
        return sb6.toString();
    }

    @Override // com.google.protobuf.v6
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public t6 C(int i16) {
        if (i16 >= this.f26945f) {
            return new m6(Arrays.copyOf(this.f26944e, i16), this.f26945f);
        }
        throw new IllegalArgumentException();
    }

    public int l(int i16, int i17) {
        d();
        g(i16);
        int[] iArr = this.f26944e;
        int i18 = iArr[i16];
        iArr[i16] = i17;
        return i18;
    }

    @Override // com.google.protobuf.h, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        d();
        for (int i16 = 0; i16 < this.f26945f; i16++) {
            if (obj.equals(Integer.valueOf(this.f26944e[i16]))) {
                int[] iArr = this.f26944e;
                System.arraycopy(iArr, i16 + 1, iArr, i16, (this.f26945f - i16) - 1);
                this.f26945f--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i16, int i17) {
        d();
        if (i17 < i16) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f26944e;
        System.arraycopy(iArr, i17, iArr, i16, this.f26945f - i17);
        this.f26945f -= i17 - i16;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i16, Object obj) {
        return Integer.valueOf(l(i16, ((Integer) obj).intValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26945f;
    }

    public m6(int[] iArr, int i16) {
        this.f26944e = iArr;
        this.f26945f = i16;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i16) {
        d();
        g(i16);
        int[] iArr = this.f26944e;
        int i17 = iArr[i16];
        if (i16 < this.f26945f - 1) {
            System.arraycopy(iArr, i16 + 1, iArr, i16, (r2 - i16) - 1);
        }
        this.f26945f--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i17);
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        e(((Integer) obj).intValue());
        return true;
    }
}
