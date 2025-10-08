package com.tencent.tencentmap.mapsdk.vector.compat.utils.a;

import com.tencent.tencentmap.mapsdk.vector.compat.utils.a.j.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class j<T extends a> {

    /* renamed from: a, reason: collision with root package name */
    public final g f202013a;

    /* renamed from: b, reason: collision with root package name */
    public final int f202014b;

    /* renamed from: c, reason: collision with root package name */
    public List<T> f202015c;

    /* renamed from: d, reason: collision with root package name */
    public List<j<T>> f202016d;

    public interface a {
        h getPoint();
    }

    public j(double d16, double d17, double d18, double d19) {
        this(new g(d16, d17, d18, d19));
    }

    public void a(T t16) {
        h point = t16.getPoint();
        if (this.f202013a.a(point.f202009a, point.f202010b)) {
            a(point.f202009a, point.f202010b, t16);
        }
    }

    public final void b() {
        ArrayList arrayList = new ArrayList(4);
        this.f202016d = arrayList;
        g gVar = this.f202013a;
        arrayList.add(new j(gVar.f202003a, gVar.f202007e, gVar.f202004b, gVar.f202008f, this.f202014b + 1));
        List<j<T>> list = this.f202016d;
        g gVar2 = this.f202013a;
        list.add(new j<>(gVar2.f202007e, gVar2.f202005c, gVar2.f202004b, gVar2.f202008f, this.f202014b + 1));
        List<j<T>> list2 = this.f202016d;
        g gVar3 = this.f202013a;
        list2.add(new j<>(gVar3.f202003a, gVar3.f202007e, gVar3.f202008f, gVar3.f202006d, this.f202014b + 1));
        List<j<T>> list3 = this.f202016d;
        g gVar4 = this.f202013a;
        list3.add(new j<>(gVar4.f202007e, gVar4.f202005c, gVar4.f202008f, gVar4.f202006d, this.f202014b + 1));
        List<T> list4 = this.f202015c;
        this.f202015c = null;
        for (T t16 : list4) {
            a(t16.getPoint().f202009a, t16.getPoint().f202010b, t16);
        }
    }

    public j(g gVar) {
        this(gVar, 0);
    }

    public j(double d16, double d17, double d18, double d19, int i16) {
        this(new g(d16, d17, d18, d19), i16);
    }

    public j(g gVar, int i16) {
        this.f202016d = null;
        this.f202013a = gVar;
        this.f202014b = i16;
    }

    public final void a(double d16, double d17, T t16) {
        List<j<T>> list = this.f202016d;
        if (list != null) {
            g gVar = this.f202013a;
            if (d17 < gVar.f202008f) {
                if (d16 < gVar.f202007e) {
                    list.get(0).a(d16, d17, t16);
                    return;
                } else {
                    list.get(1).a(d16, d17, t16);
                    return;
                }
            }
            if (d16 < gVar.f202007e) {
                list.get(2).a(d16, d17, t16);
                return;
            } else {
                list.get(3).a(d16, d17, t16);
                return;
            }
        }
        if (this.f202015c == null) {
            this.f202015c = new ArrayList();
        }
        this.f202015c.add(t16);
        if (this.f202015c.size() <= 50 || this.f202014b >= 40) {
            return;
        }
        b();
    }

    public boolean b(T t16) {
        h point = t16.getPoint();
        if (this.f202013a.a(point.f202009a, point.f202010b)) {
            return b(point.f202009a, point.f202010b, t16);
        }
        return false;
    }

    public final boolean b(double d16, double d17, T t16) {
        List<j<T>> list = this.f202016d;
        if (list != null) {
            g gVar = this.f202013a;
            if (d17 < gVar.f202008f) {
                if (d16 < gVar.f202007e) {
                    return list.get(0).b(d16, d17, t16);
                }
                return list.get(1).b(d16, d17, t16);
            }
            if (d16 < gVar.f202007e) {
                return list.get(2).b(d16, d17, t16);
            }
            return list.get(3).b(d16, d17, t16);
        }
        return this.f202015c.remove(t16);
    }

    public void a() {
        this.f202016d = null;
        List<T> list = this.f202015c;
        if (list != null) {
            list.clear();
        }
    }

    public Collection<T> a(g gVar) {
        ArrayList arrayList = new ArrayList();
        a(gVar, arrayList);
        return arrayList;
    }

    public final void a(g gVar, Collection<T> collection) {
        if (this.f202013a.b(gVar)) {
            List<j<T>> list = this.f202016d;
            if (list != null) {
                Iterator<j<T>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().a(gVar, collection);
                }
            } else if (this.f202015c != null) {
                if (gVar.a(this.f202013a)) {
                    collection.addAll(this.f202015c);
                    return;
                }
                for (T t16 : this.f202015c) {
                    if (gVar.a(t16.getPoint())) {
                        collection.add(t16);
                    }
                }
            }
        }
    }
}
