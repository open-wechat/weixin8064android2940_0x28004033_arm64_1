package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.appbrand.appusage.p3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class o1 extends ArrayList {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f84905d = new ArrayList(p3.f72132a);

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f84906e = new ArrayList(10000);

    public static void j(int i16, int i17, int i18) {
        if (i16 < 0) {
            throw new IndexOutOfBoundsException("fromIndex = " + i16);
        }
        if (i17 > i18) {
            throw new IndexOutOfBoundsException("toIndex = " + i17);
        }
        if (i16 <= i17) {
            return;
        }
        throw new IllegalArgumentException("fromIndex(" + i16 + ") > toIndex(" + i17 + ")");
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        if (!o1.class.isInstance(collection)) {
            nh5.a.g("collection type mismatch!!", false);
            return false;
        }
        synchronized (this) {
            o1 o1Var = (o1) collection;
            this.f84905d.addAll(o1Var.f84905d);
            this.f84906e.addAll(o1Var.f84906e);
        }
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public synchronized void clear() {
        this.f84905d.clear();
        this.f84906e.clear();
    }

    @Override // java.util.ArrayList
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public synchronized o1 clone() {
        o1 o1Var;
        o1Var = new o1();
        o1Var.f84905d.addAll(this.f84905d);
        o1Var.f84906e.addAll(this.f84906e);
        return o1Var;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized AppBrandRecentTaskInfo get(int i16) {
        if (i16 < this.f84905d.size()) {
            return (AppBrandRecentTaskInfo) this.f84905d.get(i16);
        }
        return (AppBrandRecentTaskInfo) this.f84906e.get(i16 - this.f84905d.size());
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public synchronized AppBrandRecentTaskInfo remove(int i16) {
        if (i16 < this.f84905d.size()) {
            return (AppBrandRecentTaskInfo) this.f84905d.remove(i16);
        }
        return (AppBrandRecentTaskInfo) this.f84906e.remove(i16 - this.f84905d.size());
    }

    public synchronized o1 h(ArrayList arrayList, ArrayList arrayList2) {
        this.f84905d.clear();
        if (!x8.L0(arrayList)) {
            this.f84905d.addAll(arrayList);
        }
        this.f84906e.clear();
        if (!x8.L0(arrayList2)) {
            this.f84906e.addAll(arrayList2);
        }
        return this;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public synchronized boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        nh5.a.g("Why you need this?? call @smoothieli fix it", false);
        return new n1(this);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public synchronized int size() {
        return this.f84905d.size() + this.f84906e.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public synchronized List subList(int i16, int i17) {
        j(i16, i17, size());
        if (i16 == i17) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(i17 - i16);
        while (i16 < i17) {
            arrayList.add(get(i16));
            i16++;
        }
        return arrayList;
    }
}
