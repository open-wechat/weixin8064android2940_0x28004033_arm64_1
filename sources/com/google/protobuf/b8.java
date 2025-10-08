package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public class b8 implements Map {

    /* renamed from: d */
    public final z8 f26543d;

    /* renamed from: e */
    public final Map f26544e;

    public b8(z8 z8Var, Map map) {
        this.f26543d = z8Var;
        this.f26544e = map;
    }

    @Override // java.util.Map
    public void clear() {
        ((d8) this.f26543d).c();
        this.f26544e.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f26544e.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f26544e.containsValue(obj);
    }

    @Override // java.util.Map
    public Set entrySet() {
        return new a8(this.f26543d, this.f26544e.entrySet());
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return this.f26544e.equals(obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f26544e.get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f26544e.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f26544e.isEmpty();
    }

    @Override // java.util.Map
    public Set keySet() {
        return new a8(this.f26543d, this.f26544e.keySet());
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        ((d8) this.f26543d).c();
        Charset charset = w6.f27264a;
        obj.getClass();
        obj2.getClass();
        return this.f26544e.put(obj, obj2);
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        ((d8) this.f26543d).c();
        for (Object obj : map.keySet()) {
            Charset charset = w6.f27264a;
            obj.getClass();
            map.get(obj).getClass();
        }
        this.f26544e.putAll(map);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        ((d8) this.f26543d).c();
        return this.f26544e.remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.f26544e.size();
    }

    public String toString() {
        return this.f26544e.toString();
    }

    @Override // java.util.Map
    public Collection values() {
        return new y7(this.f26543d, this.f26544e.values());
    }
}
