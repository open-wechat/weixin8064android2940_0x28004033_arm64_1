package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.oe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class f extends com.tencent.mm.plugin.appbrand.utils.c implements h {

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f75070g;

    static {
        new c(null);
        f75070g = oh5.h.a(b.f74947d);
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c
    public boolean c(com.tencent.mm.plugin.appbrand.utils.a aVar) {
        boolean z16;
        d task = (d) aVar;
        kotlin.jvm.internal.o.g(task, "task");
        n nVar = task.f74966g;
        synchronized (nVar) {
            z16 = nVar.f75180h;
        }
        return z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c
    public void e(com.tencent.mm.plugin.appbrand.utils.a aVar, di5.a onEnd) {
        d task = (d) aVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(onEnd, "onEnd");
        n0 n0Var = task.f74963d;
        oe oeVar = task.f74964e;
        String str = task.f74965f;
        n nVar = task.f74966g;
        a aVar2 = new a(new e(str, onEnd));
        synchronized (nVar) {
            nVar.f75179g = aVar2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthJSAPIConcurrentQueue", "runTask " + str, null);
        if (oeVar.f77595b.isRunning()) {
            n0Var.C(oeVar, task.f74966g);
        } else {
            onEnd.invoke();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.h
    public void h() {
        this.f85158e.clear();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.h
    public void l(n0 api, oe invokeContext) throws JSONException {
        kotlin.jvm.internal.o.g(api, "api");
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        StringBuilder sb6 = new StringBuilder("name[");
        sb6.append(api.k());
        sb6.append("], callbackId[");
        sb6.append(invokeContext.f77598e);
        sb6.append("], appId[");
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = invokeContext.f77595b;
        sb6.append(lVar.getAppId());
        sb6.append("] component[");
        sb6.append(lVar.getComponentId());
        sb6.append(']');
        String string = sb6.toString();
        int size = this.f85158e.size();
        int i16 = this.f85159f.get();
        JSONObject jSONObject = invokeContext.f77596c;
        long jOptLong = jSONObject.optLong("timeout", -1L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthJSAPIConcurrentQueue", "dispatch " + string + ", queueLength:" + size + ", inFlightTasksCount:" + i16 + ", timeout:" + jOptLong, null);
        jSONObject.put("queueLength", size);
        a(new d(api, invokeContext, string, new n(api, invokeContext, jOptLong)));
    }
}
