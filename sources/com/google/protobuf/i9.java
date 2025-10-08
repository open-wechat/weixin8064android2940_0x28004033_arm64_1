package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes14.dex */
public final class i9 extends h implements RandomAccess {

    /* renamed from: g, reason: collision with root package name */
    public static final i9 f26814g;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f26815e;

    /* renamed from: f, reason: collision with root package name */
    public int f26816f;

    static {
        i9 i9Var = new i9(new Object[0], 0);
        f26814g = i9Var;
        i9Var.f26761d = false;
    }

    public i9(Object[] objArr, int i16) {
        this.f26815e = objArr;
        this.f26816f = i16;
    }

    @Override // com.google.protobuf.v6
    public v6 C(int i16) {
        if (i16 >= this.f26816f) {
            return new i9(Arrays.copyOf(this.f26815e, i16), this.f26816f);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        d();
        int i16 = this.f26816f;
        Object[] objArr = this.f26815e;
        if (i16 == objArr.length) {
            this.f26815e = Arrays.copyOf(objArr, ((i16 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f26815e;
        int i17 = this.f26816f;
        this.f26816f = i17 + 1;
        objArr2[i17] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void e(int i16) {
        if (i16 < 0 || i16 >= this.f26816f) {
            throw new IndexOutOfBoundsException(g(i16));
        }
    }

    public final String g(int i16) {
        int i17 = this.f26816f;
        StringBuilder sb6 = new StringBuilder(35);
        sb6.append("Index:");
        sb6.append(i16);
        sb6.append(", Size:");
        sb6.append(i17);
        return sb6.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        e(i16);
        return this.f26815e[i16];
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i16) {
        d();
        e(i16);
        Object[] objArr = this.f26815e;
        Object obj = objArr[i16];
        if (i16 < this.f26816f - 1) {
            System.arraycopy(objArr, i16 + 1, objArr, i16, (r2 - i16) - 1);
        }
        this.f26816f--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i16, Object obj) {
        d();
        e(i16);
        Object[] objArr = this.f26815e;
        Object obj2 = objArr[i16];
        objArr[i16] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26816f;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        int i17;
        d();
        if (i16 >= 0 && i16 <= (i17 = this.f26816f)) {
            Object[] objArr = this.f26815e;
            if (i17 < objArr.length) {
                System.arraycopy(objArr, i16, objArr, i16 + 1, i17 - i16);
            } else {
                Object[] objArr2 = new Object[((i17 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i16);
                System.arraycopy(this.f26815e, i16, objArr2, i16 + 1, this.f26816f - i16);
                this.f26815e = objArr2;
            }
            this.f26815e[i16] = obj;
            this.f26816f++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(g(i16));
    }
}
