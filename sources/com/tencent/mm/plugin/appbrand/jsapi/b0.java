package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class b0 implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public final Set f75350d = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: e, reason: collision with root package name */
    public final Set f75351e = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: f, reason: collision with root package name */
    public final Set f75352f = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: g, reason: collision with root package name */
    public final Set f75353g = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: h, reason: collision with root package name */
    public final Set f75354h = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: i, reason: collision with root package name */
    public final Set f75355i = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: m, reason: collision with root package name */
    public final Set f75356m = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: n, reason: collision with root package name */
    public final Set f75357n = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: o, reason: collision with root package name */
    public boolean f75358o = true;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f75359p = new AtomicBoolean(false);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void A(x xVar) {
        this.f75352f.add(xVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void f(w wVar) {
        this.f75353g.add(wVar);
    }

    public int getComponentId() {
        return hashCode();
    }

    public void h(boolean z16) {
        boolean z17 = this.f75358o;
        if (z17 && !z16) {
            Iterator it = this.f75357n.iterator();
            if (it.hasNext()) {
                s.e.a(it.next());
                throw null;
            }
        } else if (!z17 && z16) {
            Iterator it5 = this.f75356m.iterator();
            while (it5.hasNext()) {
                ((y) it5.next()).a();
            }
        }
        this.f75358o = z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void l(x xVar) {
        this.f75352f.remove(xVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void n(w wVar) {
        this.f75353g.remove(wVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void r(v vVar) {
        this.f75351e.remove(vVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.a0
    public void x(v vVar) {
        this.f75351e.add(vVar);
    }
}
