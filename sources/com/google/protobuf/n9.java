package com.google.protobuf;

import java.util.AbstractList;
import java.util.List;

/* loaded from: classes14.dex */
public class n9 extends AbstractList implements List {

    /* renamed from: d */
    public final p9 f26955d;

    public n9(p9 p9Var) {
        this.f26955d = p9Var;
    }

    public void d() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i16) {
        return this.f26955d.m(i16, false);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26955d.l();
    }
}
