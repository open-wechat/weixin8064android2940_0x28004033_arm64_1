package com.google.gson.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;

/* loaded from: classes11.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final Map f26450a;

    /* renamed from: b, reason: collision with root package name */
    public final xa.b f26451b = xa.b.f421776a;

    public r(Map map) {
        this.f26450a = map;
    }

    public d0 a(ya.a aVar) throws NoSuchMethodException, SecurityException {
        k kVar;
        Type type = aVar.f433344b;
        Map map = this.f26450a;
        s.e.a(map.get(type));
        Class cls = aVar.f433343a;
        s.e.a(map.get(cls));
        d0 qVar = null;
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f26451b.a(declaredConstructor);
            }
            kVar = new k(this, declaredConstructor);
        } catch (NoSuchMethodException unused) {
            kVar = null;
        }
        if (kVar != null) {
            return kVar;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            qVar = SortedSet.class.isAssignableFrom(cls) ? new l(this) : EnumSet.class.isAssignableFrom(cls) ? new m(this, type) : Set.class.isAssignableFrom(cls) ? new n(this) : Queue.class.isAssignableFrom(cls) ? new o(this) : new p(this);
        } else if (Map.class.isAssignableFrom(cls)) {
            qVar = ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new q(this) : ConcurrentMap.class.isAssignableFrom(cls) ? new f(this) : SortedMap.class.isAssignableFrom(cls) ? new g(this) : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(new ya.a(((ParameterizedType) type).getActualTypeArguments()[0]).f433343a)) ? new i(this) : new h(this);
        }
        return qVar != null ? qVar : new j(this, cls, type);
    }

    public String toString() {
        return this.f26450a.toString();
    }
}
