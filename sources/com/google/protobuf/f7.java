package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes14.dex */
public class f7 extends h implements g7, RandomAccess {

    /* renamed from: f, reason: collision with root package name */
    public static final g7 f26702f;

    /* renamed from: e, reason: collision with root package name */
    public final List f26703e;

    static {
        f7 f7Var = new f7();
        f7Var.f26761d = false;
        f26702f = f7Var;
    }

    public f7() {
        this(10);
    }

    @Override // com.google.protobuf.v6
    public v6 C(int i16) {
        if (i16 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i16);
        arrayList.addAll(this.f26703e);
        return new f7(arrayList);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        d();
        this.f26703e.add(i16, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.h, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.protobuf.g7
    public g7 b() {
        return this.f26761d ? new cb(this) : this;
    }

    @Override // com.google.protobuf.g7
    public List c() {
        return Collections.unmodifiableList(this.f26703e);
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        d();
        this.f26703e.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.g7
    public y f(int i16) {
        List list = this.f26703e;
        Object obj = list.get(i16);
        y yVarJ = obj instanceof y ? (y) obj : obj instanceof String ? y.j((String) obj) : y.g((byte[]) obj);
        if (yVarJ != obj) {
            list.set(i16, yVarJ);
        }
        return yVarJ;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        String str;
        List list = this.f26703e;
        Object obj = list.get(i16);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            str = yVar.s();
            if (yVar.m()) {
                list.set(i16, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, w6.f27264a);
            kb kbVar = ob.f26987a;
            if (ob.f26987a.e(0, bArr, 0, bArr.length) == 0) {
                list.set(i16, str);
            }
        }
        return str;
    }

    @Override // com.google.protobuf.g7
    public Object getRaw(int i16) {
        return this.f26703e.get(i16);
    }

    @Override // com.google.protobuf.g7
    public void i(y yVar) {
        d();
        this.f26703e.add(yVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i16) {
        d();
        Object objRemove = this.f26703e.remove(i16);
        ((AbstractList) this).modCount++;
        return objRemove instanceof String ? (String) objRemove : objRemove instanceof y ? ((y) objRemove).s() : new String((byte[]) objRemove, w6.f27264a);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i16, Object obj) {
        d();
        Object obj2 = this.f26703e.set(i16, (String) obj);
        return obj2 instanceof String ? (String) obj2 : obj2 instanceof y ? ((y) obj2).s() : new String((byte[]) obj2, w6.f27264a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26703e.size();
    }

    public f7(int i16) {
        this(new ArrayList(i16));
    }

    @Override // com.google.protobuf.h, java.util.AbstractList, java.util.List
    public boolean addAll(int i16, Collection collection) {
        d();
        if (collection instanceof g7) {
            collection = ((g7) collection).c();
        }
        boolean zAddAll = this.f26703e.addAll(i16, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public f7(g7 g7Var) {
        this.f26703e = new ArrayList(g7Var.size());
        addAll(g7Var);
    }

    public f7(ArrayList arrayList) {
        this.f26703e = arrayList;
    }
}
