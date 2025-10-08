package com.google.gson.internal;

import java.util.AbstractSet;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class z extends AbstractSet {

    /* renamed from: d */
    public final /* synthetic */ c0 f26456d;

    public z(c0 c0Var) {
        this.f26456d = c0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f26456d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f26456d.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new y(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        b0 b0VarA;
        c0 c0Var = this.f26456d;
        c0Var.getClass();
        if (obj != null) {
            try {
                b0VarA = c0Var.a(obj, false);
            } catch (ClassCastException unused) {
            }
        } else {
            b0VarA = null;
        }
        if (b0VarA != null) {
            c0Var.d(b0VarA, true);
        }
        return b0VarA != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f26456d.f26432f;
    }
}
