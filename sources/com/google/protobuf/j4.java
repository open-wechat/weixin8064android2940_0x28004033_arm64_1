package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes14.dex */
public final class j4 extends h implements o6, RandomAccess, f9 {

    /* renamed from: g, reason: collision with root package name */
    public static final j4 f26848g;

    /* renamed from: e, reason: collision with root package name */
    public double[] f26849e;

    /* renamed from: f, reason: collision with root package name */
    public int f26850f;

    static {
        j4 j4Var = new j4(new double[0], 0);
        f26848g = j4Var;
        j4Var.f26761d = false;
    }

    public j4() {
        this(new double[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        int i17;
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        if (i16 < 0 || i16 > (i17 = this.f26850f)) {
            throw new IndexOutOfBoundsException(h(i16));
        }
        double[] dArr = this.f26849e;
        if (i17 < dArr.length) {
            System.arraycopy(dArr, i16, dArr, i16 + 1, i17 - i16);
        } else {
            double[] dArr2 = new double[((i17 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i16);
            System.arraycopy(this.f26849e, i16, dArr2, i16 + 1, this.f26850f - i16);
            this.f26849e = dArr2;
        }
        this.f26849e[i16] = dDoubleValue;
        this.f26850f++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.h, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        d();
        Charset charset = w6.f27264a;
        collection.getClass();
        if (!(collection instanceof j4)) {
            return super.addAll(collection);
        }
        j4 j4Var = (j4) collection;
        int i16 = j4Var.f26850f;
        if (i16 == 0) {
            return false;
        }
        int i17 = this.f26850f;
        if (Integer.MAX_VALUE - i17 < i16) {
            throw new OutOfMemoryError();
        }
        int i18 = i17 + i16;
        double[] dArr = this.f26849e;
        if (i18 > dArr.length) {
            this.f26849e = Arrays.copyOf(dArr, i18);
        }
        System.arraycopy(j4Var.f26849e, 0, this.f26849e, this.f26850f, j4Var.f26850f);
        this.f26850f = i18;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public void e(double d16) {
        d();
        int i16 = this.f26850f;
        double[] dArr = this.f26849e;
        if (i16 == dArr.length) {
            double[] dArr2 = new double[((i16 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i16);
            this.f26849e = dArr2;
        }
        double[] dArr3 = this.f26849e;
        int i17 = this.f26850f;
        this.f26850f = i17 + 1;
        dArr3[i17] = d16;
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j4)) {
            return super.equals(obj);
        }
        j4 j4Var = (j4) obj;
        if (this.f26850f != j4Var.f26850f) {
            return false;
        }
        double[] dArr = j4Var.f26849e;
        for (int i16 = 0; i16 < this.f26850f; i16++) {
            if (Double.doubleToLongBits(this.f26849e[i16]) != Double.doubleToLongBits(dArr[i16])) {
                return false;
            }
        }
        return true;
    }

    public final void g(int i16) {
        if (i16 < 0 || i16 >= this.f26850f) {
            throw new IndexOutOfBoundsException(h(i16));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        g(i16);
        return Double.valueOf(this.f26849e[i16]);
    }

    public final String h(int i16) {
        int i17 = this.f26850f;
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
        for (int i16 = 0; i16 < this.f26850f; i16++) {
            iB = (iB * 31) + w6.b(Double.doubleToLongBits(this.f26849e[i16]));
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i16 = this.f26850f;
        for (int i17 = 0; i17 < i16; i17++) {
            if (this.f26849e[i17] == dDoubleValue) {
                return i17;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.v6
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public o6 C(int i16) {
        if (i16 >= this.f26850f) {
            return new j4(Arrays.copyOf(this.f26849e, i16), this.f26850f);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.h, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        d();
        for (int i16 = 0; i16 < this.f26850f; i16++) {
            if (obj.equals(Double.valueOf(this.f26849e[i16]))) {
                double[] dArr = this.f26849e;
                System.arraycopy(dArr, i16 + 1, dArr, i16, (this.f26850f - i16) - 1);
                this.f26850f--;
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
        double[] dArr = this.f26849e;
        System.arraycopy(dArr, i17, dArr, i16, this.f26850f - i17);
        this.f26850f -= i17 - i16;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i16, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        d();
        g(i16);
        double[] dArr = this.f26849e;
        double d16 = dArr[i16];
        dArr[i16] = dDoubleValue;
        return Double.valueOf(d16);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26850f;
    }

    public j4(double[] dArr, int i16) {
        this.f26849e = dArr;
        this.f26850f = i16;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i16) {
        d();
        g(i16);
        double[] dArr = this.f26849e;
        double d16 = dArr[i16];
        if (i16 < this.f26850f - 1) {
            System.arraycopy(dArr, i16 + 1, dArr, i16, (r3 - i16) - 1);
        }
        this.f26850f--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d16);
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        e(((Double) obj).doubleValue());
        return true;
    }
}
