package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes14.dex */
public final class e5 extends h implements s6, RandomAccess, f9 {

    /* renamed from: g, reason: collision with root package name */
    public static final e5 f26674g;

    /* renamed from: e, reason: collision with root package name */
    public float[] f26675e;

    /* renamed from: f, reason: collision with root package name */
    public int f26676f;

    static {
        e5 e5Var = new e5(new float[0], 0);
        f26674g = e5Var;
        e5Var.f26761d = false;
    }

    public e5() {
        this(new float[10], 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        int i17;
        float fFloatValue = ((Float) obj).floatValue();
        d();
        if (i16 < 0 || i16 > (i17 = this.f26676f)) {
            throw new IndexOutOfBoundsException(h(i16));
        }
        float[] fArr = this.f26675e;
        if (i17 < fArr.length) {
            System.arraycopy(fArr, i16, fArr, i16 + 1, i17 - i16);
        } else {
            float[] fArr2 = new float[((i17 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i16);
            System.arraycopy(this.f26675e, i16, fArr2, i16 + 1, this.f26676f - i16);
            this.f26675e = fArr2;
        }
        this.f26675e[i16] = fFloatValue;
        this.f26676f++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.h, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        d();
        Charset charset = w6.f27264a;
        collection.getClass();
        if (!(collection instanceof e5)) {
            return super.addAll(collection);
        }
        e5 e5Var = (e5) collection;
        int i16 = e5Var.f26676f;
        if (i16 == 0) {
            return false;
        }
        int i17 = this.f26676f;
        if (Integer.MAX_VALUE - i17 < i16) {
            throw new OutOfMemoryError();
        }
        int i18 = i17 + i16;
        float[] fArr = this.f26675e;
        if (i18 > fArr.length) {
            this.f26675e = Arrays.copyOf(fArr, i18);
        }
        System.arraycopy(e5Var.f26675e, 0, this.f26675e, this.f26676f, e5Var.f26676f);
        this.f26676f = i18;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public void e(float f16) {
        d();
        int i16 = this.f26676f;
        float[] fArr = this.f26675e;
        if (i16 == fArr.length) {
            float[] fArr2 = new float[((i16 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i16);
            this.f26675e = fArr2;
        }
        float[] fArr3 = this.f26675e;
        int i17 = this.f26676f;
        this.f26676f = i17 + 1;
        fArr3[i17] = f16;
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e5)) {
            return super.equals(obj);
        }
        e5 e5Var = (e5) obj;
        if (this.f26676f != e5Var.f26676f) {
            return false;
        }
        float[] fArr = e5Var.f26675e;
        for (int i16 = 0; i16 < this.f26676f; i16++) {
            if (Float.floatToIntBits(this.f26675e[i16]) != Float.floatToIntBits(fArr[i16])) {
                return false;
            }
        }
        return true;
    }

    public final void g(int i16) {
        if (i16 < 0 || i16 >= this.f26676f) {
            throw new IndexOutOfBoundsException(h(i16));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        g(i16);
        return Float.valueOf(this.f26675e[i16]);
    }

    public final String h(int i16) {
        int i17 = this.f26676f;
        StringBuilder sb6 = new StringBuilder(35);
        sb6.append("Index:");
        sb6.append(i16);
        sb6.append(", Size:");
        sb6.append(i17);
        return sb6.toString();
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i16 = 0; i16 < this.f26676f; i16++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f26675e[i16]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i16 = this.f26676f;
        for (int i17 = 0; i17 < i16; i17++) {
            if (this.f26675e[i17] == fFloatValue) {
                return i17;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.v6
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public s6 C(int i16) {
        if (i16 >= this.f26676f) {
            return new e5(Arrays.copyOf(this.f26675e, i16), this.f26676f);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.h, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        d();
        for (int i16 = 0; i16 < this.f26676f; i16++) {
            if (obj.equals(Float.valueOf(this.f26675e[i16]))) {
                float[] fArr = this.f26675e;
                System.arraycopy(fArr, i16 + 1, fArr, i16, (this.f26676f - i16) - 1);
                this.f26676f--;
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
        float[] fArr = this.f26675e;
        System.arraycopy(fArr, i17, fArr, i16, this.f26676f - i17);
        this.f26676f -= i17 - i16;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i16, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        d();
        g(i16);
        float[] fArr = this.f26675e;
        float f16 = fArr[i16];
        fArr[i16] = fFloatValue;
        return Float.valueOf(f16);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26676f;
    }

    public e5(float[] fArr, int i16) {
        this.f26675e = fArr;
        this.f26676f = i16;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i16) {
        d();
        g(i16);
        float[] fArr = this.f26675e;
        float f16 = fArr[i16];
        if (i16 < this.f26676f - 1) {
            System.arraycopy(fArr, i16 + 1, fArr, i16, (r2 - i16) - 1);
        }
        this.f26676f--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f16);
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        e(((Float) obj).floatValue());
        return true;
    }
}
