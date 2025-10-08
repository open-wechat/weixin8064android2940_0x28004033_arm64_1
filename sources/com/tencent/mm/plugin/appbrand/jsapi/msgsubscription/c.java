package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import com.tencent.mm.plugin.appbrand.networking.c0;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public final class c implements ww0.a {

    /* renamed from: a */
    public static final c f77465a = new c();

    /* renamed from: b */
    public static final ConcurrentHashMap f77466b = new ConcurrentHashMap();

    @Override // ww0.a
    public int a(ww0.d rr5, ww0.b bVar, ww0.e scene) {
        kotlin.jvm.internal.o.g(rr5, "rr");
        kotlin.jvm.internal.o.g(scene, "scene");
        c0 c0Var = (c0) uc.f.a(c0.class);
        if (c0Var == null) {
            return -1;
        }
        ww0.c cVar = (ww0.c) rr5;
        ((e65.q) c0Var.z0(cVar.f417745e, scene instanceof nw0.f ? (String) f77466b.get(((nw0.f) scene).f314848a) : null, cVar.f417742b, cVar.f417743c.getClass()).b(new a(rr5, bVar, scene))).p(new b(bVar, scene));
        return 0;
    }
}
