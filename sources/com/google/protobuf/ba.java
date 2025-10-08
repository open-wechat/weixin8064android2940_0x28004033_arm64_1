package com.google.protobuf;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes14.dex */
public abstract class ba extends AbstractMap {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f26545m = 0;

    /* renamed from: d, reason: collision with root package name */
    public final int f26546d;

    /* renamed from: g, reason: collision with root package name */
    public boolean f26549g;

    /* renamed from: h, reason: collision with root package name */
    public volatile aa f26550h;

    /* renamed from: e, reason: collision with root package name */
    public List f26547e = Collections.emptyList();

    /* renamed from: f, reason: collision with root package name */
    public Map f26548f = Collections.emptyMap();

    /* renamed from: i, reason: collision with root package name */
    public Map f26551i = Collections.emptyMap();

    public ba(int i16, u9 u9Var) {
        this.f26546d = i16;
    }

    public final int a(Comparable comparable) {
        int size = this.f26547e.size() - 1;
        if (size >= 0) {
            int iCompareTo = comparable.compareTo(((y9) this.f26547e.get(size)).f27362d);
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        int i16 = 0;
        while (i16 <= size) {
            int i17 = (i16 + size) / 2;
            int iCompareTo2 = comparable.compareTo(((y9) this.f26547e.get(i17)).f27362d);
            if (iCompareTo2 < 0) {
                size = i17 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i17;
                }
                i16 = i17 + 1;
            }
        }
        return -(i16 + 1);
    }

    public final void b() {
        if (this.f26549g) {
            throw new UnsupportedOperationException();
        }
    }

    public Map.Entry c(int i16) {
        return (Map.Entry) this.f26547e.get(i16);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        b();
        if (!this.f26547e.isEmpty()) {
            this.f26547e.clear();
        }
        if (this.f26548f.isEmpty()) {
            return;
        }
        this.f26548f.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f26548f.containsKey(comparable);
    }

    public int d() {
        return this.f26547e.size();
    }

    public Iterable e() {
        return this.f26548f.isEmpty() ? x9.f27321b : this.f26548f.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f26550h == null) {
            this.f26550h = new aa(this, null);
        }
        return this.f26550h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ba)) {
            return super.equals(obj);
        }
        ba baVar = (ba) obj;
        int size = size();
        if (size != baVar.size()) {
            return false;
        }
        int iD = d();
        if (iD != baVar.d()) {
            return entrySet().equals(baVar.entrySet());
        }
        for (int i16 = 0; i16 < iD; i16++) {
            if (!c(i16).equals(baVar.c(i16))) {
                return false;
            }
        }
        if (iD != size) {
            return this.f26548f.equals(baVar.f26548f);
        }
        return true;
    }

    public final SortedMap f() {
        b();
        if (this.f26548f.isEmpty() && !(this.f26548f instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f26548f = treeMap;
            this.f26551i = treeMap.descendingMap();
        }
        return (SortedMap) this.f26548f;
    }

    public abstract void g();

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((y9) this.f26547e.get(iA)).f27363e : this.f26548f.get(comparable);
    }

    public Object h(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((y9) this.f26547e.get(iA)).setValue(obj);
        }
        b();
        boolean zIsEmpty = this.f26547e.isEmpty();
        int i16 = this.f26546d;
        if (zIsEmpty && !(this.f26547e instanceof ArrayList)) {
            this.f26547e = new ArrayList(i16);
        }
        int i17 = -(iA + 1);
        if (i17 >= i16) {
            return f().put(comparable, obj);
        }
        if (this.f26547e.size() == i16) {
            y9 y9Var = (y9) this.f26547e.remove(i16 - 1);
            f().put(y9Var.f27362d, y9Var.f27363e);
        }
        this.f26547e.add(i17, new y9(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iD = d();
        int iHashCode = 0;
        for (int i16 = 0; i16 < iD; i16++) {
            iHashCode += ((y9) this.f26547e.get(i16)).hashCode();
        }
        return this.f26548f.size() > 0 ? iHashCode + this.f26548f.hashCode() : iHashCode;
    }

    public final Object i(int i16) {
        b();
        Object obj = ((y9) this.f26547e.remove(i16)).f27363e;
        if (!this.f26548f.isEmpty()) {
            Iterator it = f().entrySet().iterator();
            List list = this.f26547e;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new y9(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return i(iA);
        }
        if (this.f26548f.isEmpty()) {
            return null;
        }
        return this.f26548f.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f26547e.size() + this.f26548f.size();
    }
}
