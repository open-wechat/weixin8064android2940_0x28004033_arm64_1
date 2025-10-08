package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public class d8 implements z8 {

    /* renamed from: a */
    public volatile boolean f26641a;

    /* renamed from: b */
    public volatile c8 f26642b;

    /* renamed from: c */
    public b8 f26643c;

    /* renamed from: d */
    public List f26644d;

    /* renamed from: e */
    public final w7 f26645e;

    public d8(w7 w7Var, c8 c8Var, Map map) {
        this.f26645e = w7Var;
        this.f26641a = true;
        this.f26642b = c8Var;
        this.f26643c = new b8(this, map);
        this.f26644d = null;
    }

    public final b8 a(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k8 k8Var = (k8) it.next();
            ((x7) this.f26645e).getClass();
            t7 t7Var = (t7) k8Var;
            linkedHashMap.put(t7Var.f27165d, t7Var.f27166e);
        }
        return new b8(this, linkedHashMap);
    }

    public final List b(b8 b8Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((a8) b8Var.entrySet()).iterator();
        while (true) {
            z7 z7Var = (z7) it;
            if (!z7Var.hasNext()) {
                return arrayList;
            }
            Map.Entry entry = (Map.Entry) z7Var.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            q7 q7VarNewBuilderForType = ((x7) this.f26645e).f27300a.newBuilderForType();
            q7VarNewBuilderForType.f27065e = key;
            q7VarNewBuilderForType.f27067g = true;
            q7VarNewBuilderForType.f27066f = value;
            q7VarNewBuilderForType.f27068h = true;
            arrayList.add(new t7(q7VarNewBuilderForType.f27064d, key, value));
        }
    }

    public void c() {
        if (!this.f26641a) {
            throw new UnsupportedOperationException();
        }
    }

    public List d() {
        c8 c8Var = this.f26642b;
        c8 c8Var2 = c8.MAP;
        if (c8Var == c8Var2) {
            synchronized (this) {
                if (this.f26642b == c8Var2) {
                    this.f26644d = b(this.f26643c);
                    this.f26642b = c8.BOTH;
                }
            }
        }
        return Collections.unmodifiableList(this.f26644d);
    }

    public Map e() {
        c8 c8Var = this.f26642b;
        c8 c8Var2 = c8.LIST;
        if (c8Var == c8Var2) {
            synchronized (this) {
                if (this.f26642b == c8Var2) {
                    this.f26643c = a(this.f26644d);
                    this.f26642b = c8.BOTH;
                }
            }
        }
        return Collections.unmodifiableMap(this.f26643c);
    }

    public boolean equals(Object obj) {
        if (obj instanceof d8) {
            return e8.e(e(), ((d8) obj).e());
        }
        return false;
    }

    public List f() {
        c8 c8Var = this.f26642b;
        c8 c8Var2 = c8.LIST;
        if (c8Var != c8Var2) {
            if (this.f26642b == c8.MAP) {
                this.f26644d = b(this.f26643c);
            }
            this.f26643c = null;
            this.f26642b = c8Var2;
        }
        return this.f26644d;
    }

    public Map g() {
        c8 c8Var = this.f26642b;
        c8 c8Var2 = c8.MAP;
        if (c8Var != c8Var2) {
            if (this.f26642b == c8.LIST) {
                this.f26643c = a(this.f26644d);
            }
            this.f26644d = null;
            this.f26642b = c8Var2;
        }
        return this.f26643c;
    }

    public int hashCode() {
        return e8.a(e());
    }

    public d8(t7 t7Var, c8 c8Var, Map map) {
        this(new x7(t7Var), c8Var, map);
    }
}
