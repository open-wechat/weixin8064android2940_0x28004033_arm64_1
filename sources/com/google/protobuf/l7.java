package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes14.dex */
public final class l7 extends h implements u6, RandomAccess, f9 {

    /* renamed from: g, reason: collision with root package name */
    public static final l7 f26915g;

    /* renamed from: e, reason: collision with root package name */
    public long[] f26916e;

    /* renamed from: f, reason: collision with root package name */
    public int f26917f;

    static {
        l7 l7Var = new l7(new long[0], 0);
        f26915g = l7Var;
        l7Var.f26761d = false;
    }

    public l7() {
        this(new long[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        int i17;
        long jLongValue = ((Long) obj).longValue();
        d();
        if (i16 < 0 || i16 > (i17 = this.f26917f)) {
            throw new IndexOutOfBoundsException(h(i16));
        }
        long[] jArr = this.f26916e;
        if (i17 < jArr.length) {
            System.arraycopy(jArr, i16, jArr, i16 + 1, i17 - i16);
        } else {
            long[] jArr2 = new long[((i17 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i16);
            System.arraycopy(this.f26916e, i16, jArr2, i16 + 1, this.f26917f - i16);
            this.f26916e = jArr2;
        }
        this.f26916e[i16] = jLongValue;
        this.f26917f++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.h, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        d();
        Charset charset = w6.f27264a;
        collection.getClass();
        if (!(collection instanceof l7)) {
            return super.addAll(collection);
        }
        l7 l7Var = (l7) collection;
        int i16 = l7Var.f26917f;
        if (i16 == 0) {
            return false;
        }
        int i17 = this.f26917f;
        if (Integer.MAX_VALUE - i17 < i16) {
            throw new OutOfMemoryError();
        }
        int i18 = i17 + i16;
        long[] jArr = this.f26916e;
        if (i18 > jArr.length) {
            this.f26916e = Arrays.copyOf(jArr, i18);
        }
        System.arraycopy(l7Var.f26916e, 0, this.f26916e, this.f26917f, l7Var.f26917f);
        this.f26917f = i18;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public void e(long j16) {
        d();
        int i16 = this.f26917f;
        long[] jArr = this.f26916e;
        if (i16 == jArr.length) {
            long[] jArr2 = new long[((i16 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i16);
            this.f26916e = jArr2;
        }
        long[] jArr3 = this.f26916e;
        int i17 = this.f26917f;
        this.f26917f = i17 + 1;
        jArr3[i17] = j16;
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l7)) {
            return super.equals(obj);
        }
        l7 l7Var = (l7) obj;
        if (this.f26917f != l7Var.f26917f) {
            return false;
        }
        long[] jArr = l7Var.f26916e;
        for (int i16 = 0; i16 < this.f26917f; i16++) {
            if (this.f26916e[i16] != jArr[i16]) {
                return false;
            }
        }
        return true;
    }

    public final void g(int i16) {
        if (i16 < 0 || i16 >= this.f26917f) {
            throw new IndexOutOfBoundsException(h(i16));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        g(i16);
        return Long.valueOf(this.f26916e[i16]);
    }

    public final String h(int i16) {
        int i17 = this.f26917f;
        StringBuilder sb6 = new StringBuilder(35);
        sb6.append("Index:");
        sb6.append(i16);
        sb6.append(", Size:");
        sb6.append(i17);
        return sb6.toString();
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iB = 1;
        for (int i16 = 0; i16 < this.f26917f; i16++) {
            iB = (iB * 31) + w6.b(this.f26916e[i16]);
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i16 = this.f26917f;
        for (int i17 = 0; i17 < i16; i17++) {
            if (this.f26916e[i17] == jLongValue) {
                return i17;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.v6
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public u6 C(int i16) {
        if (i16 >= this.f26917f) {
            return new l7(Arrays.copyOf(this.f26916e, i16), this.f26917f);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.h, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        d();
        for (int i16 = 0; i16 < this.f26917f; i16++) {
            if (obj.equals(Long.valueOf(this.f26916e[i16]))) {
                long[] jArr = this.f26916e;
                System.arraycopy(jArr, i16 + 1, jArr, i16, (this.f26917f - i16) - 1);
                this.f26917f--;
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
        long[] jArr = this.f26916e;
        System.arraycopy(jArr, i17, jArr, i16, this.f26917f - i17);
        this.f26917f -= i17 - i16;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i16, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        d();
        g(i16);
        long[] jArr = this.f26916e;
        long j16 = jArr[i16];
        jArr[i16] = jLongValue;
        return Long.valueOf(j16);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26917f;
    }

    public l7(long[] jArr, int i16) {
        this.f26916e = jArr;
        this.f26917f = i16;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i16) {
        d();
        g(i16);
        long[] jArr = this.f26916e;
        long j16 = jArr[i16];
        if (i16 < this.f26917f - 1) {
            System.arraycopy(jArr, i16 + 1, jArr, i16, (r3 - i16) - 1);
        }
        this.f26917f--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j16);
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        e(((Long) obj).longValue());
        return true;
    }
}
