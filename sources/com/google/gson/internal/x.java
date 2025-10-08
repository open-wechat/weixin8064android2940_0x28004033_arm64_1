package com.google.gson.internal;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public class x extends AbstractSet {

    /* renamed from: d */
    public final /* synthetic */ c0 f26455d;

    public x(c0 c0Var) {
        this.f26455d = c0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f26455d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return (obj instanceof Map.Entry) && this.f26455d.b((Map.Entry) obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new w(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        c0 c0Var;
        b0 b0VarB;
        if (!(obj instanceof Map.Entry) || (b0VarB = (c0Var = this.f26455d).b((Map.Entry) obj)) == null) {
            return false;
        }
        c0Var.d(b0VarB, true);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f26455d.f26432f;
    }
}
