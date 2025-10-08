package com.tencent.mm.plugin.appbrand.launching;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class r2 extends nt0.s7 {

    /* renamed from: a */
    public final String f80223a;

    public r2(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f80223a = appId;
    }

    public static final Object d(r2 r2Var, Continuation continuation) {
        boolean zContains;
        r2Var.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        rd5.u0 u0Var = rd5.t0.f344539d;
        o2 o2Var = new o2(rVar);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(o2Var, 5000L, false);
        com.tencent.mm.plugin.appbrand.service.f4 f4Var = (com.tencent.mm.plugin.appbrand.service.f4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.f4.class);
        String appId = r2Var.f80223a;
        p2 p2Var = new p2(r2Var, rVar);
        com.tencent.mm.plugin.appbrand.appcache.e eVar = (com.tencent.mm.plugin.appbrand.appcache.e) f4Var;
        eVar.getClass();
        kotlin.jvm.internal.o.g(appId, "appId");
        ConcurrentHashMap concurrentHashMap = eVar.f71122e;
        Collection arrayList = (List) concurrentHashMap.get(appId);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        concurrentHashMap.put(appId, arrayList);
        Object obj = eVar.f71122e.get(appId);
        kotlin.jvm.internal.o.d(obj);
        ((List) obj).add(p2Var);
        com.tencent.mm.plugin.appbrand.appcache.c cVar = eVar.f71121d;
        cVar.getClass();
        synchronized (cVar.f71083a) {
            List list = cVar.f71084b;
            zContains = list != null ? ((ArrayList) list).contains(appId) : false;
        }
        if (!zContains) {
            p2Var.a();
        }
        Object objI = rVar.i();
        return objI == uh5.a.f373049d ? objI : oh5.f0.f319900a;
    }

    @Override // nt0.s7
    public String a() {
        return "MicroMsg.AppLaunchFileCleanBlockingRunner";
    }

    @Override // nt0.s7
    public boolean b(int i16) {
        return true;
    }

    @Override // nt0.s7
    public void c(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppLaunchFileCleanBlockingRunner", "transfer for appId:" + this.f80223a + ", start", null);
        kotlinx.coroutines.l.f(null, new q2(this, null), 1, null);
    }
}
