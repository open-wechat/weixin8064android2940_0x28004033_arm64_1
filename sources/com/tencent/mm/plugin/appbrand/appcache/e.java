package com.tencent.mm.plugin.appbrand.appcache;

import java.util.concurrent.ConcurrentHashMap;

@cv4.b(dependencies = {com.tencent.mm.plugin.appbrand.app.h9.class})
/* loaded from: classes7.dex */
public final class e extends bv4.w implements com.tencent.mm.plugin.appbrand.service.f4 {

    /* renamed from: d, reason: collision with root package name */
    public final c f71121d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f71122e;

    public e() {
        c cVar = new c();
        d dVar = new d(this);
        synchronized (cVar.f71083a) {
            cVar.f71085c = dVar;
        }
        this.f71121d = cVar;
        this.f71122e = new ConcurrentHashMap();
    }
}
