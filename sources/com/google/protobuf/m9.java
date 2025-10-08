package com.google.protobuf;

import java.util.AbstractList;
import java.util.List;

/* loaded from: classes14.dex */
public class m9 extends AbstractList implements List {

    /* renamed from: d */
    public final p9 f26946d;

    public m9(p9 p9Var) {
        this.f26946d = p9Var;
    }

    public void d() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        return this.f26946d.k(i16);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26946d.l();
    }
}
