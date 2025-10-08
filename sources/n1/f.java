package n1;

import java.util.Map;

/* loaded from: classes12.dex */
public final class f extends ph5.m {

    /* renamed from: d */
    public d f308074d;

    /* renamed from: e */
    public p1.d f308075e;

    /* renamed from: f */
    public u f308076f;

    /* renamed from: g */
    public Object f308077g;

    /* renamed from: h */
    public int f308078h;

    /* renamed from: i */
    public int f308079i;

    public f(d map) {
        kotlin.jvm.internal.o.g(map, "map");
        this.f308074d = map;
        this.f308075e = new p1.d();
        this.f308076f = map.f308069d;
        this.f308079i = map.f308070e;
    }

    public d b() {
        u uVar = this.f308076f;
        d dVar = this.f308074d;
        if (uVar != dVar.f308069d) {
            this.f308075e = new p1.d();
            dVar = new d(this.f308076f, this.f308079i);
        }
        this.f308074d = dVar;
        return dVar;
    }

    public void c(int i16) {
        this.f308079i = i16;
        this.f308078h++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        u uVar = u.f308093e;
        this.f308076f = u.f308093e;
        c(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f308076f.d(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.f308076f.g(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.f308077g = null;
        this.f308076f = this.f308076f.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f308077g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map from) {
        kotlin.jvm.internal.o.g(from, "from");
        d dVarB = from instanceof d ? (d) from : null;
        if (dVarB == null) {
            f fVar = from instanceof f ? (f) from : null;
            dVarB = fVar != null ? fVar.b() : null;
        }
        if (dVarB == null) {
            super.putAll(from);
            return;
        }
        p1.a aVar = new p1.a(0, 1, null);
        int i16 = this.f308079i;
        this.f308076f = this.f308076f.m(dVarB.f308069d, 0, aVar, this);
        int i17 = (dVarB.f308070e + i16) - aVar.f323640a;
        if (i16 != i17) {
            c(i17);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i16 = this.f308079i;
        u uVarO = this.f308076f.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (uVarO == null) {
            u uVar = u.f308093e;
            uVarO = u.f308093e;
        }
        this.f308076f = uVarO;
        return i16 != this.f308079i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.f308077g = null;
        u uVarN = this.f308076f.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (uVarN == null) {
            u uVar = u.f308093e;
            uVarN = u.f308093e;
        }
        this.f308076f = uVarN;
        return this.f308077g;
    }
}
