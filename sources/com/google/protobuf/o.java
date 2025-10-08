package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes14.dex */
public final class o extends h implements n6, RandomAccess, f9 {

    /* renamed from: g, reason: collision with root package name */
    public static final o f26957g;

    /* renamed from: e, reason: collision with root package name */
    public boolean[] f26958e;

    /* renamed from: f, reason: collision with root package name */
    public int f26959f;

    static {
        o oVar = new o(new boolean[0], 0);
        f26957g = oVar;
        oVar.f26761d = false;
    }

    public o() {
        this(new boolean[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        int i17;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        if (i16 < 0 || i16 > (i17 = this.f26959f)) {
            throw new IndexOutOfBoundsException(h(i16));
        }
        boolean[] zArr = this.f26958e;
        if (i17 < zArr.length) {
            System.arraycopy(zArr, i16, zArr, i16 + 1, i17 - i16);
        } else {
            boolean[] zArr2 = new boolean[((i17 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i16);
            System.arraycopy(this.f26958e, i16, zArr2, i16 + 1, this.f26959f - i16);
            this.f26958e = zArr2;
        }
        this.f26958e[i16] = zBooleanValue;
        this.f26959f++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.h, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        d();
        Charset charset = w6.f27264a;
        collection.getClass();
        if (!(collection instanceof o)) {
            return super.addAll(collection);
        }
        o oVar = (o) collection;
        int i16 = oVar.f26959f;
        if (i16 == 0) {
            return false;
        }
        int i17 = this.f26959f;
        if (Integer.MAX_VALUE - i17 < i16) {
            throw new OutOfMemoryError();
        }
        int i18 = i17 + i16;
        boolean[] zArr = this.f26958e;
        if (i18 > zArr.length) {
            this.f26958e = Arrays.copyOf(zArr, i18);
        }
        System.arraycopy(oVar.f26958e, 0, this.f26958e, this.f26959f, oVar.f26959f);
        this.f26959f = i18;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public void e(boolean z16) {
        d();
        int i16 = this.f26959f;
        boolean[] zArr = this.f26958e;
        if (i16 == zArr.length) {
            boolean[] zArr2 = new boolean[((i16 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i16);
            this.f26958e = zArr2;
        }
        boolean[] zArr3 = this.f26958e;
        int i17 = this.f26959f;
        this.f26959f = i17 + 1;
        zArr3[i17] = z16;
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return super.equals(obj);
        }
        o oVar = (o) obj;
        if (this.f26959f != oVar.f26959f) {
            return false;
        }
        boolean[] zArr = oVar.f26958e;
        for (int i16 = 0; i16 < this.f26959f; i16++) {
            if (this.f26958e[i16] != zArr[i16]) {
                return false;
            }
        }
        return true;
    }

    public final void g(int i16) {
        if (i16 < 0 || i16 >= this.f26959f) {
            throw new IndexOutOfBoundsException(h(i16));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        g(i16);
        return Boolean.valueOf(this.f26958e[i16]);
    }

    public final String h(int i16) {
        int i17 = this.f26959f;
        StringBuilder sb6 = new StringBuilder(35);
        sb6.append("Index:");
        sb6.append(i16);
        sb6.append(", Size:");
        sb6.append(i17);
        return sb6.toString();
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iA = 1;
        for (int i16 = 0; i16 < this.f26959f; i16++) {
            iA = (iA * 31) + w6.a(this.f26958e[i16]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i16 = this.f26959f;
        for (int i17 = 0; i17 < i16; i17++) {
            if (this.f26958e[i17] == zBooleanValue) {
                return i17;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.v6
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public n6 C(int i16) {
        if (i16 >= this.f26959f) {
            return new o(Arrays.copyOf(this.f26958e, i16), this.f26959f);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.h, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        d();
        for (int i16 = 0; i16 < this.f26959f; i16++) {
            if (obj.equals(Boolean.valueOf(this.f26958e[i16]))) {
                boolean[] zArr = this.f26958e;
                System.arraycopy(zArr, i16 + 1, zArr, i16, (this.f26959f - i16) - 1);
                this.f26959f--;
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
        boolean[] zArr = this.f26958e;
        System.arraycopy(zArr, i17, zArr, i16, this.f26959f - i17);
        this.f26959f -= i17 - i16;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i16, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d();
        g(i16);
        boolean[] zArr = this.f26958e;
        boolean z16 = zArr[i16];
        zArr[i16] = zBooleanValue;
        return Boolean.valueOf(z16);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26959f;
    }

    public o(boolean[] zArr, int i16) {
        this.f26958e = zArr;
        this.f26959f = i16;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i16) {
        d();
        g(i16);
        boolean[] zArr = this.f26958e;
        boolean z16 = zArr[i16];
        if (i16 < this.f26959f - 1) {
            System.arraycopy(zArr, i16 + 1, zArr, i16, (r2 - i16) - 1);
        }
        this.f26959f--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z16);
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        e(((Boolean) obj).booleanValue());
        return true;
    }
}
