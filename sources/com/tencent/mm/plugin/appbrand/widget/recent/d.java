package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class d {

    /* renamed from: d, reason: collision with root package name */
    public final Object f86681d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f86682e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final Set f86683f = new LinkedHashSet();

    public d(Object obj) {
        this.f86681d = obj;
        f(new a(this));
    }

    public final void b(ht4.o0 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        synchronized (this.f86683f) {
            this.f86683f.add(listener);
        }
    }

    public abstract void f(ht4.o0 o0Var);

    public abstract void l(String str, ht4.u0 u0Var);

    public Object n(d2 cacheConfig) {
        kotlin.jvm.internal.o.g(cacheConfig, "cacheConfig");
        Object objP = p(cacheConfig.f86690a);
        synchronized (this.f86682e) {
            m2.j("MicroMsg.AbsAppBrandStorageWithCache", "queryAndCache for config: [" + cacheConfig + ']', null);
            this.f86682e.put(cacheConfig, objP);
        }
        return objP;
    }

    public final Object o(Object... args) {
        Object obj;
        kotlin.jvm.internal.o.g(args, "args");
        d2 d2Var = new d2(Arrays.copyOf(args, args.length));
        synchronized (this.f86682e) {
            obj = ((LinkedHashMap) this.f86682e).get(d2Var);
        }
        if (obj != null) {
            m2.j("MicroMsg.AbsAppBrandStorageWithCache", "cache hit, return cache for config: [" + d2Var + ']', null);
            return obj;
        }
        Object objN = n(d2Var);
        m2.j("MicroMsg.AbsAppBrandStorageWithCache", "no cache for config: [" + d2Var + "], do query through delegate", null);
        return objN;
    }

    public abstract Object p(Object[] objArr);

    public final void q(ht4.o0 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        synchronized (this.f86683f) {
            this.f86683f.remove(listener);
            m2.j("MicroMsg.AbsAppBrandStorageWithCache", "removed: " + this.f86683f.size(), null);
        }
    }
}
